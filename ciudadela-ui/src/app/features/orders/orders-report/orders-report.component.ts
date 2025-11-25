import { Component, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { OrdersService, ReportResponse, OrderPendingDTO } from '../../../core/services/orders.service';
import { EndDateService } from '../../../core/services/end-date.service';
import { Observable } from 'rxjs';

@Component({
  selector: 'app-orders-report',
  standalone: true,
  imports: [CommonModule, MatTableModule, MatPaginatorModule, MatButtonModule, MatCardModule],
  templateUrl: './orders-report.component.html',
  styleUrl: './orders-report.component.scss'
})
export class OrdersReportComponent {
  loading = false;
  endDate$!: Observable<string>;
  report: ReportResponse | null = null;
  error = '';
  displayedColumns: string[] = ['id','type','x','y','startDate','endDate'];
  dataSource = new MatTableDataSource<OrderPendingDTO>([]);
  @ViewChild(MatPaginator) paginator!: MatPaginator;

  constructor(private orders: OrdersService, private endDateService: EndDateService) {}

  ngOnInit() {
    this.endDate$ = this.endDateService.endDate$;
    this.refresh();
  }

  refresh() {
    this.loading = true;
    this.error = '';
    this.endDateService.refresh();
    this.orders.getReport().subscribe({
      next: (r) => {
        this.report = r;
        this.dataSource.data = r.pending;
        if (this.paginator) {
          this.dataSource.paginator = this.paginator;
        }
        this.loading = false;
      },
      error: () => { this.error = 'Error obteniendo reporte'; this.loading = false;}
});
}
}
