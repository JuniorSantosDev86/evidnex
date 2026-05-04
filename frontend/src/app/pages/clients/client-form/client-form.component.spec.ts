import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { of } from 'rxjs';

import { ClientService } from '../../../core/clients/client.service';
import { ClientFormComponent } from './client-form.component';

describe('ClientFormComponent', () => {
  let fixture: ComponentFixture<ClientFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ClientFormComponent],
      providers: [
        provideHttpClient(),
        provideRouter([]),
        {
          provide: ClientService,
          useValue: {
            create: () => of({ id: 'client-1' })
          }
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(ClientFormComponent);
    fixture.detectChanges();
  });

  it('should render client form', () => {
    expect(fixture.nativeElement.textContent).toContain('Novo cliente');
  });
});
