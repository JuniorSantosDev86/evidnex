package br.com.evidnex.casefile.dto;

import br.com.evidnex.casefile.domain.CaseFileStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record CaseFileResponse(
        UUID id,
        UUID clientId,
        CaseClientResponse client,
        String title,
        String description,
        CaseFileStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime archivedAt
) {
}
