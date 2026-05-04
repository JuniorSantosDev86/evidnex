package br.com.evidnex.casefile.service;

import br.com.evidnex.auth.service.CurrentUserService;
import br.com.evidnex.casefile.domain.CaseFile;
import br.com.evidnex.casefile.dto.CaseClientResponse;
import br.com.evidnex.casefile.dto.CaseFileCreateRequest;
import br.com.evidnex.casefile.dto.CaseFileResponse;
import br.com.evidnex.casefile.dto.CaseFileUpdateRequest;
import br.com.evidnex.casefile.repository.CaseFileRepository;
import br.com.evidnex.client.domain.Client;
import br.com.evidnex.client.service.ClientService;
import br.com.evidnex.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CaseFileService {

    private final CaseFileRepository caseFileRepository;
    private final ClientService clientService;
    private final CurrentUserService currentUserService;

    public CaseFileService(
            CaseFileRepository caseFileRepository,
            ClientService clientService,
            CurrentUserService currentUserService
    ) {
        this.caseFileRepository = caseFileRepository;
        this.clientService = clientService;
        this.currentUserService = currentUserService;
    }

    @Transactional
    public CaseFileResponse create(CaseFileCreateRequest request) {
        UUID workspaceId = currentWorkspaceId();
        Client client = clientService.findClientInWorkspace(request.clientId(), workspaceId);
        CaseFile caseFile = caseFileRepository.save(new CaseFile(
                workspaceId,
                client.getId(),
                request.title(),
                request.description()
        ));
        return toResponse(caseFile, client);
    }

    @Transactional(readOnly = true)
    public List<CaseFileResponse> list() {
        UUID workspaceId = currentWorkspaceId();
        return caseFileRepository.findAllByWorkspaceIdOrderByCreatedAtDesc(workspaceId)
                .stream()
                .map(caseFile -> toResponse(caseFile, clientService.findClientInWorkspace(caseFile.getClientId(), workspaceId)))
                .toList();
    }

    @Transactional(readOnly = true)
    public CaseFileResponse detail(UUID id) {
        UUID workspaceId = currentWorkspaceId();
        CaseFile caseFile = findCaseFileInWorkspace(id, workspaceId);
        Client client = clientService.findClientInWorkspace(caseFile.getClientId(), workspaceId);
        return toResponse(caseFile, client);
    }

    @Transactional
    public CaseFileResponse update(UUID id, CaseFileUpdateRequest request) {
        UUID workspaceId = currentWorkspaceId();
        CaseFile caseFile = findCaseFileInWorkspace(id, workspaceId);
        Client client = clientService.findClientInWorkspace(request.clientId(), workspaceId);
        caseFile.update(client.getId(), request.title(), request.description(), request.status());
        return toResponse(caseFile, client);
    }

    @Transactional
    public CaseFileResponse archive(UUID id) {
        UUID workspaceId = currentWorkspaceId();
        CaseFile caseFile = findCaseFileInWorkspace(id, workspaceId);
        caseFile.archive();
        Client client = clientService.findClientInWorkspace(caseFile.getClientId(), workspaceId);
        return toResponse(caseFile, client);
    }

    @Transactional
    public CaseFileResponse reopen(UUID id) {
        UUID workspaceId = currentWorkspaceId();
        CaseFile caseFile = findCaseFileInWorkspace(id, workspaceId);
        caseFile.reopen();
        Client client = clientService.findClientInWorkspace(caseFile.getClientId(), workspaceId);
        return toResponse(caseFile, client);
    }

    private CaseFile findCaseFileInWorkspace(UUID id, UUID workspaceId) {
        return caseFileRepository.findByIdAndWorkspaceId(id, workspaceId)
                .orElseThrow(ResourceNotFoundException::new);
    }

    private UUID currentWorkspaceId() {
        return currentUserService.getAuthenticatedUser().workspaceId();
    }

    private CaseFileResponse toResponse(CaseFile caseFile, Client client) {
        return new CaseFileResponse(
                caseFile.getId(),
                caseFile.getClientId(),
                new CaseClientResponse(client.getId(), client.getName()),
                caseFile.getTitle(),
                caseFile.getDescription(),
                caseFile.getStatus(),
                caseFile.getCreatedAt(),
                caseFile.getUpdatedAt(),
                caseFile.getArchivedAt()
        );
    }
}
