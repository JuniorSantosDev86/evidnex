package br.com.evidnex.client;

import br.com.evidnex.casefile.domain.CaseFileStatus;
import br.com.evidnex.casefile.repository.CaseFileRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:evidnex-sprint3-test;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "app.jwt.secret=test_secret_with_enough_length_for_hmac",
        "app.jwt.expiration-minutes=60",
        "app.jwt.issuer=evidnex-test"
})
@AutoConfigureMockMvc
class ClientAndCaseFileIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CaseFileRepository caseFileRepository;

    @Test
    void shouldCreateValidateListDetailUpdateAndIsolateClientsByWorkspace() throws Exception {
        String tokenA = registerAndToken("Ana Silva");
        String tokenB = registerAndToken("Bia Souza");

        JsonNode clientA = createClient(tokenA, "Cliente A");
        createClient(tokenB, "Cliente B");

        mockMvc.perform(post("/api/clients")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": ""
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Dados invalidos"));

        mockMvc.perform(get("/api/clients")
                        .header("Authorization", "Bearer " + tokenA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Cliente A"));

        mockMvc.perform(get("/api/clients/{id}", clientA.get("id").asText())
                        .header("Authorization", "Bearer " + tokenA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Cliente A"));

        mockMvc.perform(put("/api/clients/{id}", clientA.get("id").asText())
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Cliente A Editado",
                                  "email": "cliente-a@example.com",
                                  "phone": "(11) 99999-9999",
                                  "document": "123",
                                  "notes": "Observacao operacional"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Cliente A Editado"))
                .andExpect(jsonPath("$.email").value("cliente-a@example.com"));

        mockMvc.perform(get("/api/clients/{id}", clientA.get("id").asText())
                        .header("Authorization", "Bearer " + tokenB))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Recurso nao encontrado"));
    }

    @Test
    void shouldCreateValidateListDetailArchiveReopenAndIsolateCaseFilesByWorkspace() throws Exception {
        String tokenA = registerAndToken("Carla Lima");
        String tokenB = registerAndToken("Diego Reis");
        String clientAId = createClient(tokenA, "Cliente A").get("id").asText();
        String clientBId = createClient(tokenB, "Cliente B").get("id").asText();

        JsonNode caseA = createCaseFile(tokenA, clientAId, "Projeto A");
        createCaseFile(tokenB, clientBId, "Projeto B");

        assertThat(caseA.get("status").asText()).isEqualTo(CaseFileStatus.OPEN.name());

        mockMvc.perform(post("/api/cases")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "clientId": "%s",
                                  "title": ""
                                }
                                """.formatted(clientAId)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Dados invalidos"));

        mockMvc.perform(post("/api/cases")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "clientId": "%s",
                                  "title": "Projeto com cliente errado"
                                }
                                """.formatted(clientBId)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Recurso nao encontrado"));

        mockMvc.perform(get("/api/cases")
                        .header("Authorization", "Bearer " + tokenA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Projeto A"));

        mockMvc.perform(get("/api/cases/{id}", caseA.get("id").asText())
                        .header("Authorization", "Bearer " + tokenA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Projeto A"))
                .andExpect(jsonPath("$.client.id").value(clientAId));

        mockMvc.perform(get("/api/cases/{id}", caseA.get("id").asText())
                        .header("Authorization", "Bearer " + tokenB))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Recurso nao encontrado"));

        mockMvc.perform(put("/api/cases/{id}", caseA.get("id").asText())
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "clientId": "%s",
                                  "title": "Projeto A Editado",
                                  "description": "Descricao atualizada",
                                  "status": "IN_PROGRESS"
                                }
                                """.formatted(clientAId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Projeto A Editado"))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));

        JsonNode archived = objectMapper.readTree(mockMvc.perform(post("/api/cases/{id}/archive", caseA.get("id").asText())
                        .header("Authorization", "Bearer " + tokenA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ARCHIVED"))
                .andExpect(jsonPath("$.archivedAt").isNotEmpty())
                .andReturn()
                .getResponse()
                .getContentAsString());

        assertThat(caseFileRepository.findById(UUID.fromString(archived.get("id").asText()))).isPresent();

        mockMvc.perform(post("/api/cases/{id}/reopen", caseA.get("id").asText())
                        .header("Authorization", "Bearer " + tokenA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("OPEN"))
                .andExpect(jsonPath("$.archivedAt").doesNotExist());
    }

    @Test
    void shouldBlockPrivateSprint3RouteWithoutAuthenticationAndKeepAuthFlowWorking() throws Exception {
        mockMvc.perform(get("/api/clients"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Nao autenticado"));

        String token = registerAndToken("Erica Costa");

        mockMvc.perform(get("/api/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user.email").isNotEmpty())
                .andExpect(jsonPath("$.workspace.name").value("Workspace de Erica Costa"));
    }

    private JsonNode createClient(String token, String name) throws Exception {
        String response = mockMvc.perform(post("/api/clients")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "%s",
                                  "email": "%s@example.com",
                                  "phone": "(11) 99999-9999",
                                  "document": "doc",
                                  "notes": "Observacao"
                                }
                                """.formatted(name, name.toLowerCase().replace(" ", "-"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name))
                .andReturn()
                .getResponse()
                .getContentAsString();

        return objectMapper.readTree(response);
    }

    private JsonNode createCaseFile(String token, String clientId, String title) throws Exception {
        String response = mockMvc.perform(post("/api/cases")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "clientId": "%s",
                                  "title": "%s",
                                  "description": "Descricao operacional"
                                }
                                """.formatted(clientId, title)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value(title))
                .andReturn()
                .getResponse()
                .getContentAsString();

        return objectMapper.readTree(response);
    }

    private String registerAndToken(String name) throws Exception {
        String email = "user-" + UUID.randomUUID() + "@example.com";
        String response = mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "%s",
                                  "email": "%s",
                                  "password": "senha-segura-123"
                                }
                                """.formatted(name, email)))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        return objectMapper.readTree(response).get("token").asText();
    }
}
