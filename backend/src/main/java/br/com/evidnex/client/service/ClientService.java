package br.com.evidnex.client.service;

import br.com.evidnex.auth.service.CurrentUserService;
import br.com.evidnex.client.domain.Client;
import br.com.evidnex.client.dto.ClientRequest;
import br.com.evidnex.client.dto.ClientResponse;
import br.com.evidnex.client.repository.ClientRepository;
import br.com.evidnex.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final CurrentUserService currentUserService;

    public ClientService(ClientRepository clientRepository, CurrentUserService currentUserService) {
        this.clientRepository = clientRepository;
        this.currentUserService = currentUserService;
    }

    @Transactional
    public ClientResponse create(ClientRequest request) {
        UUID workspaceId = currentWorkspaceId();
        Client client = clientRepository.save(new Client(
                workspaceId,
                request.name(),
                request.email(),
                request.phone(),
                request.document(),
                request.notes()
        ));
        return toResponse(client);
    }

    @Transactional(readOnly = true)
    public List<ClientResponse> list() {
        UUID workspaceId = currentWorkspaceId();
        return clientRepository.findAllByWorkspaceIdOrderByCreatedAtDesc(workspaceId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ClientResponse detail(UUID id) {
        return toResponse(findClientInCurrentWorkspace(id));
    }

    @Transactional
    public ClientResponse update(UUID id, ClientRequest request) {
        Client client = findClientInCurrentWorkspace(id);
        client.update(
                request.name(),
                request.email(),
                request.phone(),
                request.document(),
                request.notes()
        );
        return toResponse(client);
    }

    @Transactional(readOnly = true)
    public Client findClientInCurrentWorkspace(UUID id) {
        return findClientInWorkspace(id, currentWorkspaceId());
    }

    @Transactional(readOnly = true)
    public Client findClientInWorkspace(UUID id, UUID workspaceId) {
        return clientRepository.findByIdAndWorkspaceId(id, workspaceId)
                .orElseThrow(ResourceNotFoundException::new);
    }

    private UUID currentWorkspaceId() {
        return currentUserService.getAuthenticatedUser().workspaceId();
    }

    private ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getName(),
                client.getEmail(),
                client.getPhone(),
                client.getDocument(),
                client.getNotes(),
                client.getCreatedAt(),
                client.getUpdatedAt()
        );
    }
}
