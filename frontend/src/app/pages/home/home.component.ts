import { Component, OnInit } from '@angular/core';
import { NgIf } from '@angular/common';
import { RouterLink } from '@angular/router';
import { finalize } from 'rxjs';

import { HealthApiService, HealthResponse } from '../../core/api/health-api.service';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [NgIf, RouterLink],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent implements OnInit {
  isLoading = true;
  apiStatus: HealthResponse | null = null;
  hasError = false;

  constructor(private readonly healthApiService: HealthApiService) {
  }

  ngOnInit(): void {
    this.healthApiService.check()
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (response) => {
          this.apiStatus = response;
          this.hasError = false;
        },
        error: () => {
          this.apiStatus = null;
          this.hasError = true;
        }
      });
  }
}
