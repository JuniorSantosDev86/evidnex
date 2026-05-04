export interface Client {
  id: string;
  name: string;
  email: string | null;
  phone: string | null;
  document: string | null;
  notes: string | null;
  createdAt: string;
  updatedAt: string;
}

export interface ClientPayload {
  name: string;
  email: string;
  phone: string;
  document: string;
  notes: string;
}
