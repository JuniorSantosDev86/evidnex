package br.com.evidnex.shared.exception;

public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException() {
        super("Ja existe uma conta com este e-mail.");
    }
}
