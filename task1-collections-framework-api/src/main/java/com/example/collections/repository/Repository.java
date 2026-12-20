package com.example.collections.repository;

import com.example.collections.model.Identifiable;
import java.util.List;
import java.util.Optional;

/** Generic repository contract implemented on top of different collection types. */
public interface Repository<T extends Identifiable<ID>, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    boolean deleteById(ID id);
    boolean existsById(ID id);
    int count();
    void clear();
}
