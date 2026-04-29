package br.com.evidnex.shared.exception;

public class AuthenticatedUserNotFoundException extends RuntimeException {

    public AuthenticatedUserNotFoundException() {
        super("Usuario autenticado nao foi encontrado.");
    }
}
