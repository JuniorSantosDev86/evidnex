import { Component, OnInit } from '@angular/core';
import { NgIf } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { finalize } from 'rxjs';

import { AuthService } from '../../../core/auth/auth.service';
import { ClientService } from '../../../core/clients/client.service';

@Component({
  selector: 'app-client-form',
  standalone: true,
  imports: [NgIf, ReactiveFormsModule, RouterLink],
  templateUrl: './client-form.component.html',
  styleUrl: './client-form.component.css'
})
export class ClientFormComponent implements OnInit {
  readonly clientId = this.route.snapshot.paramMap.get('id');
  readonly isEdit = Boolean(this.clientId);
  isLoading = false;
  errorMessage = '';
  successMessage = '';

  form = this.formBuilder.nonNullable.group({
    name: ['', [Validators.required, Validators.maxLength(180)]],
    email: ['', [Validators.email, Validators.maxLength(180)]],
    phone: ['', [Validators.maxLength(40)]],
    document: ['', [Validators.maxLength(80)]],
    notes: ['', [Validators.maxLength(2000)]]
  });

  constructor(
    private readonly formBuilder: FormBuilder,
    private readonly clientService: ClientService,
    private readonly authService: AuthService,
    private readonly route: ActivatedRoute,
    private readonly router: Router
  ) {
  }

  ngOnInit(): void {
    if (!this.clientId) {
      return;
    }
    this.isLoading = true;
    this.clientService.detail(this.clientId)
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (client) => this.form.patchValue({
          name: client.name,
          email: client.email || '',
          phone: client.phone || '',
          document: client.document || '',
          notes: client.notes || ''
        }),
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }

  submit(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (this.form.invalid) {
      this.form.markAllAsTouched();
      this.errorMessage = 'Revise os dados do cliente e tente novamente.';
      return;
    }

    this.isLoading = true;
    const request = this.clientId
      ? this.clientService.update(this.clientId, this.form.getRawValue())
      : this.clientService.create(this.form.getRawValue());

    request.pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (client) => {
          this.successMessage = this.isEdit ? 'Cliente atualizado com sucesso.' : 'Cliente criado com sucesso.';
          this.router.navigateByUrl(`/app/clients/${client.id}`);
        },
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }
}
