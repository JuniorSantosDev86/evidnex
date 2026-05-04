import { Component, OnInit } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { finalize } from 'rxjs';

import { AuthService } from '../../../core/auth/auth.service';
import { CaseFileStatus, caseStatusLabels, editableCaseStatuses } from '../../../core/cases/case-file.models';
import { CaseFileService } from '../../../core/cases/case-file.service';
import { Client } from '../../../core/clients/client.models';
import { ClientService } from '../../../core/clients/client.service';

@Component({
  selector: 'app-case-form',
  standalone: true,
  imports: [NgFor, NgIf, ReactiveFormsModule, RouterLink],
  templateUrl: './case-form.component.html',
  styleUrl: './case-form.component.css'
})
export class CaseFormComponent implements OnInit {
  readonly caseId = this.route.snapshot.paramMap.get('id');
  readonly isEdit = Boolean(this.caseId);
  readonly statuses = editableCaseStatuses;
  readonly statusLabels = caseStatusLabels;
  clients: Client[] = [];
  isLoading = false;
  errorMessage = '';

  form = this.formBuilder.nonNullable.group({
    clientId: ['', [Validators.required]],
    title: ['', [Validators.required, Validators.maxLength(180)]],
    description: ['', [Validators.maxLength(4000)]],
    status: ['OPEN' as CaseFileStatus, [Validators.required]]
  });

  constructor(
    private readonly formBuilder: FormBuilder,
    private readonly caseFileService: CaseFileService,
    private readonly clientService: ClientService,
    private readonly authService: AuthService,
    private readonly route: ActivatedRoute,
    private readonly router: Router
  ) {
  }

  ngOnInit(): void {
    this.isLoading = true;
    this.clientService.list()
      .subscribe({
        next: (clients) => {
          this.clients = clients;
          if (!this.isEdit && clients.length > 0) {
            this.form.patchValue({ clientId: clients[0].id });
          }
        },
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });

    if (!this.caseId) {
      this.isLoading = false;
      return;
    }

    this.caseFileService.detail(this.caseId)
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (caseFile) => this.form.patchValue({
          clientId: caseFile.clientId,
          title: caseFile.title,
          description: caseFile.description || '',
          status: caseFile.status === 'ARCHIVED' ? 'OPEN' : caseFile.status
        }),
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }

  submit(): void {
    this.errorMessage = '';

    if (this.form.invalid) {
      this.form.markAllAsTouched();
      this.errorMessage = 'Revise os dados do caso e tente novamente.';
      return;
    }

    this.isLoading = true;
    const value = this.form.getRawValue();
    const request = this.caseId
      ? this.caseFileService.update(this.caseId, value)
      : this.caseFileService.create({
        clientId: value.clientId,
        title: value.title,
        description: value.description
      });

    request.pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (caseFile) => this.router.navigateByUrl(`/app/cases/${caseFile.id}`),
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }
}
