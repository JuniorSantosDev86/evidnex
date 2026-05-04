package br.com.evidnex.shared.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException() {
        super("O recurso solicitado nao foi encontrado.");
    }
}
