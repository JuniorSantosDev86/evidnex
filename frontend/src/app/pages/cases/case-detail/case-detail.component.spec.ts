import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { ActivatedRoute, convertToParamMap, provideRouter } from '@angular/router';
import { of } from 'rxjs';

import { CaseFileService } from '../../../core/cases/case-file.service';
import { CaseDetailComponent } from './case-detail.component';

describe('CaseDetailComponent', () => {
  let fixture: ComponentFixture<CaseDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CaseDetailComponent],
      providers: [
        provideHttpClient(),
        provideRouter([]),
        {
          provide: ActivatedRoute,
          useValue: {
            snapshot: {
              paramMap: convertToParamMap({ id: 'case-1' })
            }
          }
        },
        {
          provide: CaseFileService,
          useValue: {
            detail: () => of({
              id: 'case-1',
              clientId: 'client-1',
              client: {
                id: 'client-1',
                name: 'Cliente A'
              },
              title: 'Projeto A',
              description: null,
              status: 'OPEN',
              createdAt: '',
              updatedAt: '',
              archivedAt: null
            })
          }
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(CaseDetailComponent);
    fixture.detectChanges();
  });

  it('should render empty timeline message', () => {
    expect(fixture.nativeElement.textContent).toContain('Eventos serão registrados na próxima etapa.');
  });
});
