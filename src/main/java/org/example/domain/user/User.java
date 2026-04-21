package org.example.domain.user;

import org.example.domain.shared.AbstractEntity;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

public class User extends AbstractEntity
{
    private Uuid uuid;

    private Email email;

    private Password password;

    private Set<Role> roles = new HashSet<>();

    private Instant registeredAt;

    private Instant modifiedAt;

    protected User() {}

    public User(Email email, Password password) {
        this.email = email;
        this.password = password;
        this.roles.add(Role.USER);
    }

    public Uuid getId() { return uuid; }

    public void setId(Uuid uuid) { this.uuid = uuid; }

    public Email getEmail() {
        return email;
    }

    public void setEmail(Email email) {
        this.email = email;
    }

    public Password getPassword() {
        return password;
    }

    public void setPassword(Password password) {
        this.password = password;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void addRole(Role role) {
        this.roles.add(role);
    }
}
