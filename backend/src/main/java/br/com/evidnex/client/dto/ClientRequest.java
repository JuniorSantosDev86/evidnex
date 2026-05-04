package br.com.evidnex.client.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClientRequest(
        @NotBlank(message = "Informe o nome do cliente.")
        @Size(max = 180, message = "O nome do cliente deve ter no maximo 180 caracteres.")
        String name,

        @Email(message = "Informe um e-mail valido.")
        @Size(max = 180, message = "O e-mail deve ter no maximo 180 caracteres.")
        String email,

        @Size(max = 40, message = "O telefone deve ter no maximo 40 caracteres.")
        String phone,

        @Size(max = 80, message = "O documento deve ter no maximo 80 caracteres.")
        String document,

        @Size(max = 2000, message = "As observacoes devem ter no maximo 2000 caracteres.")
        String notes
) {
}
