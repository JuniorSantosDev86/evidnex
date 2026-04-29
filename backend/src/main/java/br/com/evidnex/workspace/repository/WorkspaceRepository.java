package br.com.evidnex.workspace.repository;

import br.com.evidnex.workspace.domain.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkspaceRepository extends JpaRepository<Workspace, UUID> {
}
