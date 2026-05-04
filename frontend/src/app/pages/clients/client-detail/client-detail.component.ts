import { Component, OnInit } from '@angular/core';
import { NgIf } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { finalize } from 'rxjs';

import { AuthService } from '../../../core/auth/auth.service';
import { Client } from '../../../core/clients/client.models';
import { ClientService } from '../../../core/clients/client.service';

@Component({
  selector: 'app-client-detail',
  standalone: true,
  imports: [NgIf, RouterLink],
  templateUrl: './client-detail.component.html',
  styleUrl: './client-detail.component.css'
})
export class ClientDetailComponent implements OnInit {
  client: Client | null = null;
  isLoading = true;
  errorMessage = '';

  constructor(
    private readonly route: ActivatedRoute,
    private readonly clientService: ClientService,
    private readonly authService: AuthService
  ) {
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (!id) {
      this.errorMessage = 'Cliente nao encontrado.';
      this.isLoading = false;
      return;
    }

    this.clientService.detail(id)
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (client) => this.client = client,
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }
}
