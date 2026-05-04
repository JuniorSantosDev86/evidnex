import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { of } from 'rxjs';

import { ClientService } from '../../../core/clients/client.service';
import { ClientListComponent } from './client-list.component';

describe('ClientListComponent', () => {
  let fixture: ComponentFixture<ClientListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ClientListComponent],
      providers: [
        provideHttpClient(),
        provideRouter([]),
        {
          provide: ClientService,
          useValue: {
            list: () => of([])
          }
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(ClientListComponent);
    fixture.detectChanges();
  });

  it('should render empty client list', () => {
    expect(fixture.nativeElement.textContent).toContain('Nenhum cliente cadastrado ainda');
  });
});
