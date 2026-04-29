package br.com.evidnex.auth.security;

import java.security.MessageDigest;

final class MessageDigestSafeEquals {

    private MessageDigestSafeEquals() {
    }

    static boolean equals(byte[] expected, byte[] actual) {
        return MessageDigest.isEqual(expected, actual);
    }
}
