package br.com.evidnex.client.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ClientResponse(
        UUID id,
        String name,
        String email,
        String phone,
        String document,
        String notes,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
