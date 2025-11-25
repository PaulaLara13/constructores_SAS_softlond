import { Component, OnInit } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';
import { AsyncPipe, CommonModule } from '@angular/common';
import { MatToolbarModule } from '@angular/material/toolbar';
import { EndDateService } from './core/services/end-date.service';
import { Observable } from 'rxjs';
import { AuthService } from './core/auth/auth.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterOutlet, RouterLink, RouterLinkActive, MatToolbarModule, AsyncPipe],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent implements OnInit {
  title = 'ciudadela-ui';
  endDate$!: Observable<string>;

  constructor(private endDateService: EndDateService, private auth: AuthService) {}

  ngOnInit(): void {
    this.endDate$ = this.endDateService.endDate$;
    this.endDateService.refresh();
  }

  isAuth(): boolean { 
    console.info(''+this.auth.isAuthenticated())
    return this.auth.isAuthenticated(); 
  }
  hasRole(role: 'ADMIN' | 'EMPLOYER' | 'CLIENT'): boolean { return this.auth.hasRole(role); }
  logout(): void { this.auth.logout(); }
}
