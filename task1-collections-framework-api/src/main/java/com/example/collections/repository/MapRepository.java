package com.example.collections.repository;

import com.example.collections.model.Identifiable;
import com.example.collections.util.Validator;
import java.util.*;

/** Map-backed repository: O(1) lookup by id; saving an existing id replaces (updates) the entity. */
public class MapRepository<T extends Identifiable<ID>, ID> implements Repository<T, ID> {
    private final Map<ID, T> store = new LinkedHashMap<>();

    @Override public T save(T entity) {
        Validator.requireNonNull(entity, "entity");
        Validator.requireNonNull(entity.getId(), "entity id");
        store.put(entity.getId(), entity);
        return entity;
    }
    @Override public Optional<T> findById(ID id) {
        Validator.requireNonNull(id, "id");
        return Optional.ofNullable(store.get(id));
    }
    @Override public List<T> findAll() { return new ArrayList<>(store.values()); }
    @Override public boolean deleteById(ID id) {
        Validator.requireNonNull(id, "id");
        return store.remove(id) != null;
    }
    @Override public boolean existsById(ID id) {
        Validator.requireNonNull(id, "id");
        return store.containsKey(id);
    }
    @Override public int count() { return store.size(); }
    @Override public void clear() { store.clear(); }
}
