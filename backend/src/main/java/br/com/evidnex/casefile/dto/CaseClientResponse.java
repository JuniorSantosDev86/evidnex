package br.com.evidnex.casefile.dto;

import java.util.UUID;

public record CaseClientResponse(
        UUID id,
        String name
) {
}
