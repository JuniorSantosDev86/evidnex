import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { Client, ClientPayload } from './client.models';

@Injectable({
  providedIn: 'root'
})
export class ClientService {
  private readonly apiUrl = `${environment.apiBaseUrl}/api/clients`;

  constructor(private readonly httpClient: HttpClient) {
  }

  list(): Observable<Client[]> {
    return this.httpClient.get<Client[]>(this.apiUrl);
  }

  detail(id: string): Observable<Client> {
    return this.httpClient.get<Client>(`${this.apiUrl}/${id}`);
  }

  create(payload: ClientPayload): Observable<Client> {
    return this.httpClient.post<Client>(this.apiUrl, payload);
  }

  update(id: string, payload: ClientPayload): Observable<Client> {
    return this.httpClient.put<Client>(`${this.apiUrl}/${id}`, payload);
  }
}
