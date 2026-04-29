package br.com.evidnex.auth.dto;

import java.time.LocalDateTime;

public record AuthResponse(
        String token,
        LocalDateTime expiresAt,
        UserSummaryResponse user,
        WorkspaceSummaryResponse workspace
) {
}
