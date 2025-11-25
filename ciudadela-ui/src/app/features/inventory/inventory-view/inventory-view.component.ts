import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { InventoryService } from '../../../core/services/inventory.service';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';


@Component({
  selector: 'app-inventory-view',
  standalone: true,
  imports: [CommonModule, MatButtonModule,MatCardModule,MatTableModule],
  templateUrl: './inventory-view.component.html',
  styleUrl: './inventory-view.component.scss'
})
export class InventoryViewComponent {
  loading = false;
  error = '';
  data: Record<string, number> | null = null;

  constructor(private inventory: InventoryService) {}

  ngOnInit() {
    this.refresh();
  }

  refresh() {
    this.loading = true;
    this.error = '';
    this.inventory.getSnapshot().subscribe({
      next: (d) => { this.data = d; this.loading = false; },
      error: () => { this.error = 'Error obteniendo inventario'; this.loading = false; }
    });
  }
}
