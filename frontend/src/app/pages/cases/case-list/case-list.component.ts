import { Component, OnInit } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { RouterLink } from '@angular/router';
import { finalize } from 'rxjs';

import { AuthService } from '../../../core/auth/auth.service';
import { CaseFile, caseStatusLabels } from '../../../core/cases/case-file.models';
import { CaseFileService } from '../../../core/cases/case-file.service';

@Component({
  selector: 'app-case-list',
  standalone: true,
  imports: [NgFor, NgIf, RouterLink],
  templateUrl: './case-list.component.html',
  styleUrl: './case-list.component.css'
})
export class CaseListComponent implements OnInit {
  readonly statusLabels = caseStatusLabels;
  cases: CaseFile[] = [];
  isLoading = true;
  errorMessage = '';

  constructor(
    private readonly caseFileService: CaseFileService,
    private readonly authService: AuthService
  ) {
  }

  ngOnInit(): void {
    this.caseFileService.list()
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: (cases) => this.cases = cases,
        error: (error) => this.errorMessage = this.authService.getErrorMessage(error)
      });
  }
}
