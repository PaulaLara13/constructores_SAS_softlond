import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { OrdersService } from './orders.service';

@Injectable({ providedIn: 'root' })
export class EndDateService {
  private readonly endDateSubject = new BehaviorSubject<string>('');
  readonly endDate$ = this.endDateSubject.asObservable();

  constructor(private orders: OrdersService) {}

  refresh() {
    this.orders.getEndDate().subscribe({
      next: (e) => this.endDateSubject.next(e.projectEndDate || ''),
      error: () => this.endDateSubject.next('')
  });
}
}
