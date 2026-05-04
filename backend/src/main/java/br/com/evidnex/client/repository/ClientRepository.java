package br.com.evidnex.client.repository;

import br.com.evidnex.client.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {

    List<Client> findAllByWorkspaceIdOrderByCreatedAtDesc(UUID workspaceId);

    Optional<Client> findByIdAndWorkspaceId(UUID id, UUID workspaceId);
}
