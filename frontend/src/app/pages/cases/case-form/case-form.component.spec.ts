import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { of } from 'rxjs';

import { CaseFileService } from '../../../core/cases/case-file.service';
import { ClientService } from '../../../core/clients/client.service';
import { CaseFormComponent } from './case-form.component';

describe('CaseFormComponent', () => {
  let fixture: ComponentFixture<CaseFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CaseFormComponent],
      providers: [
        provideHttpClient(),
        provideRouter([]),
        {
          provide: ClientService,
          useValue: {
            list: () => of([
              {
                id: 'client-1',
                name: 'Cliente A',
                email: null,
                phone: null,
                document: null,
                notes: null,
                createdAt: '',
                updatedAt: ''
              }
            ])
          }
        },
        {
          provide: CaseFileService,
          useValue: {
            create: () => of({ id: 'case-1' })
          }
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(CaseFormComponent);
    fixture.detectChanges();
  });

  it('should render case form', () => {
    expect(fixture.nativeElement.textContent).toContain('Novo caso');
  });
});
