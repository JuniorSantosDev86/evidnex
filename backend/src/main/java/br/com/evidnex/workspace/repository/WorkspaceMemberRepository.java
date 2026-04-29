package br.com.evidnex.workspace.repository;

import br.com.evidnex.workspace.domain.WorkspaceMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface WorkspaceMemberRepository extends JpaRepository<WorkspaceMember, UUID> {

    Optional<WorkspaceMember> findFirstByUserId(UUID userId);
}
