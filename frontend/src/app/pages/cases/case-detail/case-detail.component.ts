import { Component, OnInit } from '@angular/core';
import { NgIf } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { finalize } from 'rxjs';

import { AuthService } from '../../../core/auth/auth.service';
import { CaseFile, caseStatusLabels } from '../../../core/cases/case-file.models';
import { CaseFileService } from '../../../core/cases/case-file.service';

@Component({
  selector: 'app-case-detail',
  standalone: true,
  imports: [NgIf, RouterLink],
  templateUrl: './case-detail.component.html',
  styleUrl: './case-detail.component.css'
})
export class CaseDetailComponent implements OnInit {
  readonly statusLabels = caseStatusLabels;
  caseFile: CaseFile | null = null;
  isLoading = true;
  isSaving = false;
  errorMessage = '';

  constructor(
    private readonly route: ActivatedRoute,
    private readonly caseFileService: CaseFileService,
    private readonly authService: AuthService
  ) {
  }

  ngOnInit(): void {
    this.loadCase();
  }

  archive(): void {
    if (!this.caseFile) {
      return;
    }
    this.isSaving = true;
    this.caseFileService.archive(this.caseFile.id)
      .pipe(finalize(() => this.isSaving = false))
      .subscribe({
        next: (caseFile) => this.caseFile = caseFile,
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }

  reopen(): void {
    if (!this.caseFile) {
      return;
    }
    this.isSaving = true;
    this.caseFileService.reopen(this.caseFile.id)
      .pipe(finalize(() => this.isSaving = false))
      .subscribe({
        next: (caseFile) => this.caseFile = caseFile,
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }

  private loadCase(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (!id) {
      this.errorMessage = 'Caso nao encontrado.';
      this.isLoading = false;
      return;
    }

    this.caseFileService.detail(id)
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (caseFile) => this.caseFile = caseFile,
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }
}
