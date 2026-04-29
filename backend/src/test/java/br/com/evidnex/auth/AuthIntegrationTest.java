package br.com.evidnex.auth;

import br.com.evidnex.user.domain.User;
import br.com.evidnex.user.repository.UserRepository;
import br.com.evidnex.workspace.repository.WorkspaceMemberRepository;
import br.com.evidnex.workspace.repository.WorkspaceRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:evidnex-test;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "app.jwt.secret=test_secret_with_enough_length_for_hmac",
        "app.jwt.expiration-minutes=60",
        "app.jwt.issuer=evidnex-test"
})
@AutoConfigureMockMvc
class AuthIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkspaceRepository workspaceRepository;

    @Autowired
    private WorkspaceMemberRepository workspaceMemberRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void shouldRegisterUserCreateWorkspaceAssociateOwnerAndHashPassword() throws Exception {
        String email = uniqueEmail();

        JsonNode response = register("Ana Silva", email, "senha-segura-123");

        User user = userRepository.findByEmail(email).orElseThrow();

        assertThat(response.get("token").asText()).isNotBlank();
        assertThat(response.get("expiresAt").asText()).isNotBlank();
        assertThat(response.at("/user/email").asText()).isEqualTo(email);
        assertThat(response.at("/workspace/name").asText()).isEqualTo("Workspace de Ana Silva");
        assertThat(workspaceRepository.findById(UUID.fromString(response.at("/workspace/id").asText()))).isPresent();
        assertThat(workspaceMemberRepository.findFirstByUserId(user.getId())).isPresent();
        assertThat(user.getPasswordHash()).isNotEqualTo("senha-segura-123");
        assertThat(passwordEncoder.matches("senha-segura-123", user.getPasswordHash())).isTrue();
    }

    @Test
    void shouldRejectRegistrationWithExistingEmail() throws Exception {
        String email = uniqueEmail();
        register("Ana Silva", email, "senha-segura-123");

        String payload = """
                {
                  "name": "Ana Silva",
                  "email": "%s",
                  "password": "senha-segura-123"
                }
                """.formatted(email);

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("E-mail ja cadastrado"));
    }

    @Test
    void shouldRejectRegistrationWithInvalidPassword() throws Exception {
        String payload = """
                {
                  "name": "Ana Silva",
                  "email": "%s",
                  "password": "123"
                }
                """.formatted(uniqueEmail());

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Dados invalidos"))
                .andExpect(jsonPath("$.message").isNotEmpty());
    }

    @Test
    void shouldLoginWithValidCredentials() throws Exception {
        String email = uniqueEmail();
        register("Ana Silva", email, "senha-segura-123");

        JsonNode response = login(email, "senha-segura-123");

        assertThat(response.get("token").asText()).isNotBlank();
        assertThat(response.at("/user/email").asText()).isEqualTo(email);
        assertThat(response.at("/workspace/name").asText()).isEqualTo("Workspace de Ana Silva");
    }

    @Test
    void shouldRejectLoginWithInvalidCredentials() throws Exception {
        String email = uniqueEmail();
        register("Ana Silva", email, "senha-segura-123");

        String payload = """
                {
                  "email": "%s",
                  "password": "senha-errada"
                }
                """.formatted(email);

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Credenciais invalidas"));
    }

    @Test
    void shouldReturnMeWhenAuthenticated() throws Exception {
        String email = uniqueEmail();
        register("Ana Silva", email, "senha-segura-123");
        String token = login(email, "senha-segura-123").get("token").asText();

        mockMvc.perform(get("/api/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user.email").value(email))
                .andExpect(jsonPath("$.workspace.name").value("Workspace de Ana Silva"));
    }

    @Test
    void shouldBlockMeWithoutAuthentication() throws Exception {
        mockMvc.perform(get("/api/me"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Nao autenticado"));
    }

    private JsonNode register(String name, String email, String password) throws Exception {
        String payload = """
                {
                  "name": "%s",
                  "email": "%s",
                  "password": "%s"
                }
                """.formatted(name, email, password);

        String response = mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        return objectMapper.readTree(response);
    }

    private JsonNode login(String email, String password) throws Exception {
        String payload = """
                {
                  "email": "%s",
                  "password": "%s"
                }
                """.formatted(email, password);

        String response = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        return objectMapper.readTree(response);
    }

    private String uniqueEmail() {
        return "user-" + UUID.randomUUID() + "@example.com";
    }
}
