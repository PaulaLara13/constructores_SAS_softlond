import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class InventoryService {
  private readonly base = '/api';

  constructor(private http: HttpClient) {}

  getSnapshot(): Observable<Record<string, number>> {
    return this.http.get<Record<string, number>>(`${this.base}/inventory`);
  }
}
