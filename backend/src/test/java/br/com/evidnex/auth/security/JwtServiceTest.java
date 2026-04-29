package br.com.evidnex.auth.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    @Test
    void shouldGenerateAndValidateTokenWithExpiration() {
        JwtService service = new JwtService(
                new ObjectMapper(),
                "test_secret_with_enough_length",
                60,
                "evidnex-test"
        );
        AuthenticatedUser user = new AuthenticatedUser(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "Ana",
                "ana@example.com"
        );

        JwtToken token = service.generate(user);

        assertThat(token.value()).isNotBlank();
        assertThat(token.expiresAt()).isNotNull();
        assertThat(service.validate(token.value())).contains(user);
    }

    @Test
    void shouldRejectExpiredToken() {
        JwtService service = new JwtService(
                new ObjectMapper(),
                "test_secret_with_enough_length",
                0,
                "evidnex-test"
        );

        JwtToken token = service.generate(new AuthenticatedUser(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "Ana",
                "ana@example.com"
        ));

        assertThat(service.validate(token.value())).isEmpty();
    }
}
