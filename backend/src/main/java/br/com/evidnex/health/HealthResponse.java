package br.com.evidnex.health;

public record HealthResponse(
        String status,
        String service,
        String environment
) {
}
