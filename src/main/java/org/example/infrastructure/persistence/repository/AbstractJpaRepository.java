package org.example.infrastructure.persistence.repository;

import jakarta.persistence.EntityManager;
import org.example.domain.shared.AbstractEntity;
import org.example.domain.shared.Repository;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

public abstract class AbstractJpaRepository<T extends AbstractEntity, ID extends Serializable> implements Repository<T, ID> {
    protected final EntityManager entityManager;
    private final Class<T> entityClass;

    protected AbstractJpaRepository(EntityManager entityManager, Class<T> entityClass) {
        this.entityManager = entityManager;
        this.entityClass = entityClass;
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(entityManager.find(entityClass, id));
    }

    @Override
    public List<T> findAll() {
        return entityManager
                .createQuery("FROM " + entityClass.getSimpleName(), entityClass)
                .getResultList();
    }

    @Override
    public T save(T entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);

            return entity;
        }

        return entityManager.merge(entity);
    }

    @Override
    public void delete(T entity) {
        entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
    }

    @Override
    public boolean existsById(ID id) {
        return entityManager.find(entityClass, id) != null;
    }
}
