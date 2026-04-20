package org.example.domain.shared;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

public interface Repository<T extends AbstractEntity, ID extends Serializable> {
    Optional<T> findById(ID id);
    List<T> findAll();
    T save(T entity);
    void delete(T entity);
    boolean existsById(ID id);
}
