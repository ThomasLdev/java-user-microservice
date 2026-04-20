# Roadmap — besoins métier à implémenter

Liste de fonctionnalités à ajouter au projet, organisée par complexité croissante. Chaque niveau introduit un ou plusieurs concepts Java / JPA nouveaux.

Étape 2 — Value objects Email et Password
- Email record avec validation
- Password record qui représente un password hashé (pas un plain-text)
- Adapter User pour les utiliser

Étape 3 — UserRepository interface + implémentation JPA
- Interface UserRepository dans domain/user/
- Classe JpaUserRepository dans infrastructure/persistence/user/
- Méthodes : save(User), findById(Long), findByEmail(Email), existsByEmail(Email)

Étape 4 — Le use case RegisterUser
- RegisterUserCommand (record avec les inputs)
- RegisterUser handler qui orchestre la logique
- Interface PasswordHasher + impl BcryptPasswordHasher
- Exception EmailAlreadyUsedException

Étape 5 — Le CLI (quand tu en auras envie)
- Parser les arguments en ligne de commande (Picocli ou manuel)
- Appeler le use case
- Afficher le résultat

## Niveau 1 — Validation déclarative (Bean Validation)

Ajouter Jakarta Bean Validation (`jakarta.validation`) :
- `@NotBlank`, `@Email` sur `email`
- `@NotBlank`, `@Size(min = 8)` sur `password`

**Concepts nouveaux** : validation déclarative, `Validator`, `ConstraintViolation`, groupes de validation.

## Niveau 2 — Value objects (records)

Extraire `Email` en value object strict :
- Record avec validation dans le constructeur compact
- `AttributeConverter` pour la persistance en base
- Exception métier `InvalidEmailException`

**Concepts nouveaux** : records, value objects rigoureux, `AttributeConverter` JPA.

## Niveau 3 — Profil utilisateur (@OneToOne)

Ajouter une entité `UserProfile` liée en `@OneToOne` :
- Champs : `firstName`, `lastName`, `bio`, `avatarUrl`
- Cycle de vie indépendant du `User`
- Cascade et orphan removal

**Concepts nouveaux** : relations `@OneToOne`, `cascade`, `orphanRemoval`, propriétaire de la relation.

## Niveau 4 — State machine sur UserStatus

Ajouter un enum `UserStatus` (`PENDING_VERIFICATION`, `ACTIVE`, `SUSPENDED`, `DELETED`) avec transitions contrôlées :
- Méthodes métier sur `User` : `activate()`, `suspend(String reason)`, `delete()`
- Exception `IllegalStateTransitionException` en cas de transition invalide

**Concepts nouveaux** : rich domain model, invariants transitionnels, exceptions métier, DDD avancé.

## Niveau 5 — Soft delete

Ajouter un champ `deletedAt` et appliquer le pattern soft delete :
- `@SQLDelete` pour transformer `DELETE` en `UPDATE deleted_at = NOW()`
- `@Where` pour filtrer automatiquement les lignes supprimées

**Concepts nouveaux** : filtres Hibernate, customisation SQL, patterns de suppression logique.

## Niveau 6 — Multi-tenancy via Organization (@ManyToOne)

Ajouter une entité `Organization` :
- Relation `@ManyToOne` côté `User`
- Relation inverse `@OneToMany` côté `Organization`
- Gestion des relations bidirectionnelles

**Concepts nouveaux** : relations bidirectionnelles, propriétaire de relation, `mappedBy`, stratégies de fetch, pièges de synchronisation.

## Niveau 7 — Audit automatique (createdBy, updatedBy)

Étendre le système d'audit :
- Champs `createdBy`, `updatedBy` dans un embeddable `AuditInfo`
- Interface `CurrentUserProvider` pour récupérer l'utilisateur courant
- Intégration via `@PrePersist` / `@PreUpdate`

**Concepts nouveaux** : contexte applicatif injecté dans la persistance, patterns d'auditing, cross-cutting concerns avec état.
