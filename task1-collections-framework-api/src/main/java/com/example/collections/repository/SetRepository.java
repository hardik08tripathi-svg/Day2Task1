package com.example.collections.repository;

import com.example.collections.exception.InvalidInputException;
import com.example.collections.model.Identifiable;
import com.example.collections.util.Validator;
import java.util.*;

/**
 * Set-backed repository: guarantees uniqueness (via equals/hashCode of the entity).
 * Saving an entity that already exists is rejected with a clear message.
 */
public class SetRepository<T extends Identifiable<ID>, ID> implements Repository<T, ID> {
    private final Set<T> store = new LinkedHashSet<>();

    @Override public T save(T entity) {
        Validator.requireNonNull(entity, "entity");
        Validator.requireNonNull(entity.getId(), "entity id");
        if (!store.add(entity)) {
            throw new InvalidInputException("An entity with id " + entity.getId() + " already exists.");
        }
        return entity;
    }
    @Override public Optional<T> findById(ID id) {
        Validator.requireNonNull(id, "id");
        return store.stream().filter(e -> e.getId().equals(id)).findFirst(); // O(n) - sets have no key lookup
    }
    @Override public List<T> findAll() { return new ArrayList<>(store); }
    @Override public boolean deleteById(ID id) {
        Validator.requireNonNull(id, "id");
        return store.removeIf(e -> e.getId().equals(id));
    }
    @Override public boolean existsById(ID id) { return findById(id).isPresent(); }
    @Override public int count() { return store.size(); }
    @Override public void clear() { store.clear(); }
}
