package org.example.infrastructure.persistence.user;

import jakarta.persistence.*;
import org.example.domain.shared.AbstractEntity;
import org.example.domain.shared.Timestampable;
import org.example.domain.shared.Timestamps;
import org.example.domain.user.Email;
import org.example.domain.user.Password;
import org.example.domain.user.Role;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "app_user")
public class UserJpaEntity extends AbstractEntity implements Timestampable
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Email email;

    @Column(nullable = false)
    private Password password;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
            name = "user_role",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @Column(name = "role", nullable = false)
    private Set<Role> roles = new HashSet<>();

    @Embedded
    private Timestamps timestamps = new Timestamps();

    @Override
    public Timestamps getTimestamps() {
        return timestamps;
    }

    protected UserJpaEntity() {}

    public UserJpaEntity(Email email, Password password) {
        this.email = email;
        this.password = password;
        this.roles.add(Role.USER);
    }

    public Long getId() {
        return id;
    }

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
