package br.com.evidnex;

import br.com.evidnex.health.HealthResponse;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HealthResponseTest {

    @Test
    void shouldCreateHealthResponse() {
        HealthResponse response = new HealthResponse("UP", "evidnex-backend", "local");

        assertThat(response.status()).isEqualTo("UP");
        assertThat(response.service()).isEqualTo("evidnex-backend");
        assertThat(response.environment()).isEqualTo("local");
    }
}
