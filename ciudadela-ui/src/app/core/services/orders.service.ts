import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export type ConstructionType = 'CASA'|'LAGO'|'CANCHA_FUTBOL'|'EDIFICIO'|'GIMNASIO';

export interface CreateOrderRequest {
  type: ConstructionType;
  x: number;
  y: number;
  requestedDate?: string;
}

export interface OrderResponse {
  id: number;
  type: ConstructionType | string;
  x: number;
  y: number;
  requestedDate: string;
  startDate: string;
  endDate: string;
  status: 'PENDING'|'IN_PROGRESS'|'COMPLETED'|string;
}

export interface OrderPendingDTO {
  id: number;
  type: ConstructionType | string;
  x: number;
  y: number;
  startDate: string;
  endDate: string;
}

export interface ReportResponse {
  pending: OrderPendingDTO[];
  inProgressByType: Record<string, number>;
  completedByType: Record<string, number>;
}

@Injectable({ providedIn: 'root' })
export class OrdersService {
  private readonly base = '/api';

  constructor(private http: HttpClient) {}

  createOrder(req: CreateOrderRequest): Observable<OrderResponse> {
    return this.http.post<OrderResponse>(`${this.base}/orders`, req);
  }

  getEndDate(): Observable<{ projectEndDate: string }> {
    return this.http.get<{ projectEndDate: string }>(`${this.base}/orders/end-date`);
  }

  getReport(): Observable<ReportResponse> {
    return this.http.get<ReportResponse>(`${this.base}/orders/report`);
  }
}
