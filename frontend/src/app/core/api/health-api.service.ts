import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';

export interface HealthResponse {
  status: string;
  service: string;
  environment: string;
}

@Injectable({
  providedIn: 'root'
})
export class HealthApiService {
  private readonly apiUrl = `${environment.apiBaseUrl}/api/health`;

  constructor(private readonly httpClient: HttpClient) {
  }

  check(): Observable<HealthResponse> {
    return this.httpClient.get<HealthResponse>(this.apiUrl);
  }
}
