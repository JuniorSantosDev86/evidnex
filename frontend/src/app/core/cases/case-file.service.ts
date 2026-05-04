import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { CaseFile, CaseFileCreatePayload, CaseFileUpdatePayload } from './case-file.models';

@Injectable({
  providedIn: 'root'
})
export class CaseFileService {
  private readonly apiUrl = `${environment.apiBaseUrl}/api/cases`;

  constructor(private readonly httpClient: HttpClient) {
  }

  list(): Observable<CaseFile[]> {
    return this.httpClient.get<CaseFile[]>(this.apiUrl);
  }

  detail(id: string): Observable<CaseFile> {
    return this.httpClient.get<CaseFile>(`${this.apiUrl}/${id}`);
  }

  create(payload: CaseFileCreatePayload): Observable<CaseFile> {
    return this.httpClient.post<CaseFile>(this.apiUrl, payload);
  }

  update(id: string, payload: CaseFileUpdatePayload): Observable<CaseFile> {
    return this.httpClient.put<CaseFile>(`${this.apiUrl}/${id}`, payload);
  }

  archive(id: string): Observable<CaseFile> {
    return this.httpClient.post<CaseFile>(`${this.apiUrl}/${id}/archive`, {});
  }

  reopen(id: string): Observable<CaseFile> {
    return this.httpClient.post<CaseFile>(`${this.apiUrl}/${id}/reopen`, {});
  }
}
