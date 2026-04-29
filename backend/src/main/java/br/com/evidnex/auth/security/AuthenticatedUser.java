package br.com.evidnex.auth.security;

import java.util.UUID;

public record AuthenticatedUser(
        UUID userId,
        UUID workspaceId,
        String name,
        String email
) {
}
