export interface AuthUser {
  id: string;
  name: string;
  email: string;
}

export interface AuthWorkspace {
  id: string;
  name: string;
}

export interface AuthResponse {
  token: string;
  expiresAt: string;
  user: AuthUser;
  workspace: AuthWorkspace;
}

export interface MeResponse {
  user: AuthUser;
  workspace: AuthWorkspace;
}

export interface ApiErrorResponse {
  timestamp: string;
  status: number;
  error: string;
  message: string;
  path: string;
}
