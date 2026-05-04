import { Component, OnInit } from '@angular/core';
import { NgIf } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { finalize } from 'rxjs';

import { AuthService } from '../../core/auth/auth.service';
import { MeResponse } from '../../core/auth/auth.models';

@Component({
  selector: 'app-private-home',
  standalone: true,
  imports: [NgIf, RouterLink],
  templateUrl: './private-home.component.html',
  styleUrl: './private-home.component.css'
})
export class PrivateHomeComponent implements OnInit {
  isLoading = true;
  session: MeResponse | null = null;
  errorMessage = '';

  constructor(
    private readonly authService: AuthService,
    private readonly router: Router
  ) {
  }

  ngOnInit(): void {
    this.authService.me()
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (session) => this.session = session,
        error: (error) => {
          this.errorMessage = this.authService.getErrorMessage(error);
          this.authService.logout();
        }
      });
  }

  logout(): void {
    this.authService.logout();
    this.router.navigateByUrl('/login');
  }
}
