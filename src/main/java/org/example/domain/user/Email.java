package org.example.domain.user;

import org.example.domain.user.exception.InvalidEmailException;

public record Email(String value)
{
    public Email {
        if (null == value || !value.matches(".+@.+\\..+")) {
            throw new InvalidEmailException(value);
        }

        value = value.toLowerCase().trim();
    }
}
