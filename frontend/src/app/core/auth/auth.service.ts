import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, tap } from 'rxjs';

import { environment } from '../../../environments/environment';
import { ApiErrorResponse, AuthResponse, MeResponse } from './auth.models';

interface RegisterPayload {
  name: string;
  email: string;
  password: string;
}

interface LoginPayload {
  email: string;
  password: string;
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly tokenKey = 'evidnex.auth.token';
  private readonly apiUrl = `${environment.apiBaseUrl}/api`;

  constructor(private readonly httpClient: HttpClient) {
  }

  register(payload: RegisterPayload): Observable<AuthResponse> {
    return this.httpClient.post<AuthResponse>(`${this.apiUrl}/auth/register`, payload)
      .pipe(tap((response) => this.storeToken(response.token)));
  }

  login(payload: LoginPayload): Observable<AuthResponse> {
    return this.httpClient.post<AuthResponse>(`${this.apiUrl}/auth/login`, payload)
      .pipe(tap((response) => this.storeToken(response.token)));
  }

  me(): Observable<MeResponse> {
    return this.httpClient.get<MeResponse>(`${this.apiUrl}/me`);
  }

  logout(): void {
    localStorage.removeItem(this.tokenKey);
  }

  getToken(): string | null {
    return localStorage.getItem(this.tokenKey);
  }

  isAuthenticated(): boolean {
    return Boolean(this.getToken());
  }

  getErrorMessage(error: unknown): string {
    if (error instanceof HttpErrorResponse) {
      const apiError = error.error as Partial<ApiErrorResponse> | null;
      return apiError?.message || 'Nao foi possivel concluir a operacao. Tente novamente.';
    }
    return 'Nao foi possivel concluir a operacao. Tente novamente.';
  }

  private storeToken(token: string): void {
    localStorage.setItem(this.tokenKey, token);
  }
}
