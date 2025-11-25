import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../core/auth/auth.service';
import { MatButtonModule } from '@angular/material/button';


@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, MatButtonModule],
  templateUrl: `./login.component.html`,
  styleUrl : `./login.component.scss`,
})
export class LoginComponent {
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);

  username = '';
  password = '';
  error: string | null = null;

  onSubmit() {
    this.error = null;
    this.auth.login(this.username, this.password).subscribe({
      next: (resp) => {
        this.auth.saveSession(resp);
        this.router.navigateByUrl('/orders/report');
      },
      error: () => {
        this.error = 'Credenciales inválidas';
      },
    });
  }
}
