import { Routes } from '@angular/router';
import { OrderFormComponent } from './features/orders/order-form/order-form.component';
import { OrdersReportComponent } from './features/orders/orders-report/orders-report.component';
import { InventoryViewComponent } from './features/inventory/inventory-view/inventory-view.component';
import { roleGuard } from './core/auth/role.guard';
import { LoginComponent } from './features/auth/login.component';
import { LogoutComponent } from './features/auth/logout.component';

export const routes: Routes = [
  { path: '', redirectTo: 'orders/new', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'logout', component: LogoutComponent },
  { path: 'orders/new', component: OrderFormComponent, canActivate: [roleGuard], data: { roles: ['ADMIN', 'EMPLOYER'] } },
  { path: 'orders/report', component: OrdersReportComponent, canActivate: [roleGuard], data: { roles: ['ADMIN', 'EMPLOYER', 'CLIENT'] } },
  { path: 'inventory', component: InventoryViewComponent, canActivate: [roleGuard], data: { roles: ['ADMIN'] } },
  { path: '**', redirectTo: 'orders/new' },
];
