package org.example.domain.user.exception;

public class InvalidEmailException extends RuntimeException
{
    public InvalidEmailException(String value) {
        super("Invalid email value: " + value);
    }
}
