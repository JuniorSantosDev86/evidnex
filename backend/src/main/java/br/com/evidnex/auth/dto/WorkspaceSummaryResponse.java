package br.com.evidnex.auth.dto;

import java.util.UUID;

public record WorkspaceSummaryResponse(
        UUID id,
        String name
) {
}
