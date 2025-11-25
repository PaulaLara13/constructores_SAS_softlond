import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';

export type LoginResponse = {
  accessToken: string;
  expiresInSeconds: number;
  username: string;
  roles: string[];
};

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly router = inject(Router);
  private readonly tokenKey = 'auth.token';
  private readonly rolesKey = 'auth.roles';

  login(username: string, password: string) {
    return this.http.post<LoginResponse>('/api/auth/login', { username, password });
  }

  saveSession(resp: LoginResponse) {
    localStorage.setItem(this.tokenKey, resp.accessToken);
    const normalized = (resp.roles || [])
      .filter((r): r is string => typeof r === 'string')
      .map((r) => r.toUpperCase().replace(/^ROLE_/, ''));
    localStorage.setItem(this.rolesKey, JSON.stringify(normalized));
  }

  logout() {
    localStorage.removeItem(this.tokenKey);
    localStorage.removeItem(this.rolesKey);
    this.router.navigateByUrl('/login');
  }

  getToken(): string | null {
    return localStorage.getItem(this.tokenKey);
  }

  hasRole(role: string): boolean {
    const roles = JSON.parse(localStorage.getItem(this.rolesKey) || '[]');
    return Array.isArray(roles) && roles.includes('ROLE_' + role) || roles.includes(role);
  }

  isAuthenticated(): boolean {
    return this.getToken() != null;
  }
}
