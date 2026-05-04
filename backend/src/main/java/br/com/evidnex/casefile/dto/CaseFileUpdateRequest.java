package br.com.evidnex.casefile.dto;

import br.com.evidnex.casefile.domain.CaseFileStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CaseFileUpdateRequest(
        @NotNull(message = "Selecione um cliente valido.")
        UUID clientId,

        @NotBlank(message = "Informe o titulo do caso.")
        @Size(max = 180, message = "O titulo deve ter no maximo 180 caracteres.")
        String title,

        @Size(max = 4000, message = "A descricao deve ter no maximo 4000 caracteres.")
        String description,

        @NotNull(message = "Informe o status do caso.")
        CaseFileStatus status
) {
}
