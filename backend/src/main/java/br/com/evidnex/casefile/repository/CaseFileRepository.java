package br.com.evidnex.casefile.repository;

import br.com.evidnex.casefile.domain.CaseFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CaseFileRepository extends JpaRepository<CaseFile, UUID> {

    List<CaseFile> findAllByWorkspaceIdOrderByCreatedAtDesc(UUID workspaceId);

    Optional<CaseFile> findByIdAndWorkspaceId(UUID id, UUID workspaceId);
}
