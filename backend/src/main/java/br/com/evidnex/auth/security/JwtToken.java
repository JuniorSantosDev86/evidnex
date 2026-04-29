package br.com.evidnex.auth.security;

import java.time.LocalDateTime;

public record JwtToken(
        String value,
        LocalDateTime expiresAt
) {
}
