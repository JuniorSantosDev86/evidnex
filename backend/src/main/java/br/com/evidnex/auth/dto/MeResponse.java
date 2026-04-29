package br.com.evidnex.auth.dto;

public record MeResponse(
        UserSummaryResponse user,
        WorkspaceSummaryResponse workspace
) {
}
