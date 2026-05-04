import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { of } from 'rxjs';

import { CaseFileService } from '../../../core/cases/case-file.service';
import { CaseListComponent } from './case-list.component';

describe('CaseListComponent', () => {
  let fixture: ComponentFixture<CaseListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CaseListComponent],
      providers: [
        provideHttpClient(),
        provideRouter([]),
        {
          provide: CaseFileService,
          useValue: {
            list: () => of([])
          }
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(CaseListComponent);
    fixture.detectChanges();
  });

  it('should render empty case list', () => {
    expect(fixture.nativeElement.textContent).toContain('Nenhum caso cadastrado ainda');
  });
});
