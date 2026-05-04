import { Component, OnInit } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { RouterLink } from '@angular/router';
import { finalize } from 'rxjs';

import { AuthService } from '../../../core/auth/auth.service';
import { Client } from '../../../core/clients/client.models';
import { ClientService } from '../../../core/clients/client.service';

@Component({
  selector: 'app-client-list',
  standalone: true,
  imports: [NgFor, NgIf, RouterLink],
  templateUrl: './client-list.component.html',
  styleUrl: './client-list.component.css'
})
export class ClientListComponent implements OnInit {
  clients: Client[] = [];
  isLoading = true;
  errorMessage = '';

  constructor(
    private readonly clientService: ClientService,
    private readonly authService: AuthService
  ) {
  }

  ngOnInit(): void {
    this.clientService.list()
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (clients) => this.clients = clients,
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }
}
