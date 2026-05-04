CREATE TABLE clients (
    id UUID PRIMARY KEY,
    workspace_id UUID NOT NULL,
    name VARCHAR(180) NOT NULL,
    email VARCHAR(180),
    phone VARCHAR(40),
    document VARCHAR(80),
    notes VARCHAR(2000),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_clients_workspace
        FOREIGN KEY (workspace_id)
        REFERENCES workspaces (id)
);

CREATE TABLE case_files (
    id UUID PRIMARY KEY,
    workspace_id UUID NOT NULL,
    client_id UUID NOT NULL,
    title VARCHAR(180) NOT NULL,
    description VARCHAR(4000),
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    archived_at TIMESTAMP,
    CONSTRAINT fk_case_files_workspace
        FOREIGN KEY (workspace_id)
        REFERENCES workspaces (id),
    CONSTRAINT fk_case_files_client
        FOREIGN KEY (client_id)
        REFERENCES clients (id)
);

CREATE INDEX idx_clients_workspace_id ON clients (workspace_id);
CREATE INDEX idx_case_files_workspace_id ON case_files (workspace_id);
CREATE INDEX idx_case_files_workspace_client ON case_files (workspace_id, client_id);
