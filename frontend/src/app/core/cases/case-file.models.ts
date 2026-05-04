export type CaseFileStatus =
  'OPEN'
  | 'IN_PROGRESS'
  | 'WAITING_CLIENT'
  | 'WAITING_APPROVAL'
  | 'IN_DISPUTE'
  | 'RESOLVED'
  | 'ARCHIVED';

export interface CaseClient {
  id: string;
  name: string;
}

export interface CaseFile {
  id: string;
  clientId: string;
  client: CaseClient;
  title: string;
  description: string | null;
  status: CaseFileStatus;
  createdAt: string;
  updatedAt: string;
  archivedAt: string | null;
}

export interface CaseFileCreatePayload {
  clientId: string;
  title: string;
  description: string;
}

export interface CaseFileUpdatePayload extends CaseFileCreatePayload {
  status: CaseFileStatus;
}

export const caseStatusLabels: Record<CaseFileStatus, string> = {
  OPEN: 'Aberto',
  IN_PROGRESS: 'Em andamento',
  WAITING_CLIENT: 'Aguardando cliente',
  WAITING_APPROVAL: 'Aguardando aprovação',
  IN_DISPUTE: 'Em disputa',
  RESOLVED: 'Resolvido',
  ARCHIVED: 'Arquivado'
};

export const editableCaseStatuses: CaseFileStatus[] = [
  'OPEN',
  'IN_PROGRESS',
  'WAITING_CLIENT',
  'WAITING_APPROVAL',
  'IN_DISPUTE',
  'RESOLVED'
];
