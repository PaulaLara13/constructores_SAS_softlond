import { CanActivateFn, Router, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { inject } from '@angular/core';

export const roleGuard: CanActivateFn = (route: ActivatedRouteSnapshot, _state: RouterStateSnapshot) => {
  const roles = route.data?.['roles'] as string[] | undefined;
  const router = inject(Router);
  const token = localStorage.getItem('auth.token');
  const stored = JSON.parse(localStorage.getItem('auth.roles') || '[]');
  const userRoles: string[] = Array.isArray(stored) ? stored : [];
  if (!token) {
    router.navigateByUrl('/login');
    return false;
  }
  if (!roles || roles.length === 0) return true;
  const has = roles.some((r) => userRoles.includes('ROLE_' + r) || userRoles.includes(r));
  if (!has) {
    router.navigateByUrl('/orders/report');
    return false;
  }
  return true;
};
