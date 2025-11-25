import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators, FormGroup } from '@angular/forms';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { OrdersService, CreateOrderRequest, ConstructionType } from '../../../core/services/orders.service';

@Component({
  selector: 'app-order-form',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatButtonModule,
    MatSnackBarModule,
  ],
  templateUrl: './order-form.component.html',
  styleUrl: './order-form.component.scss'
})
export class OrderFormComponent {
  types: ConstructionType[] = ['CASA','LAGO','CANCHA_FUTBOL','EDIFICIO','GIMNASIO'];
  submitting = false;

  form!: FormGroup;

  constructor(private orders: OrdersService, private fb: FormBuilder, private snack: MatSnackBar) {
    this.form = this.fb.group({
      type: ['CASA' as ConstructionType, Validators.required],
      x: [0, [Validators.required, Validators.min(0)]],
      y: [0, [Validators.required, Validators.min(0)]],
      requestedDate: ['', [Validators.pattern(/^\d{4}-\d{2}-\d{2}$/)]],
    });
  }

  submit() {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      this.snack.open('Formulario inválido', 'Cerrar', { duration: 2500 });
      return;
    }
    this.submitting = true;
    const v = this.form.getRawValue();
    const payload: CreateOrderRequest = {
      type: v.type!,
      x: Number(v.x),
      y: Number(v.y),
      requestedDate: v.requestedDate || undefined,
    };
    this.orders.createOrder(payload).subscribe({
      next: (res) => {
        this.snack.open(`Creada orden id=${res.id}`, 'Ok', { duration: 2500 });
        this.submitting = false;
        this.form.reset({ type: 'CASA', x: 0, y: 0, requestedDate: '' });
      },
      error: (err) => {
        const msg = err?.error?.message || 'Error creando la orden';
        this.snack.open(msg, 'Cerrar', { duration: 3000 });
        this.submitting = false;
      }
    });
  }
}
