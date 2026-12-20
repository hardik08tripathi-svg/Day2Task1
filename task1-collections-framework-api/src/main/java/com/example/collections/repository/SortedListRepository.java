package com.example.collections.repository;

import com.example.collections.exception.InvalidInputException;
import com.example.collections.model.Identifiable;
import com.example.collections.util.Validator;
import java.util.*;

/**
 * List-backed repository that is always kept sorted by the supplied comparator.
 * Inserts use binary search to find the correct position, so findAll() is always in order.
 * Saving an existing id replaces it and re-positions it.
 */
public class SortedListRepository<T extends Identifiable<ID>, ID> implements Repository<T, ID> {
    private final List<T> list = new ArrayList<>();
    private final Comparator<? super T> comparator;

    public SortedListRepository(Comparator<? super T> comparator) {
        this.comparator = Validator.requireNonNull(comparator, "comparator");
    }

    @Override public T save(T entity) {
        Validator.requireNonNull(entity, "entity");
        Validator.requireNonNull(entity.getId(), "entity id");
        list.removeIf(e -> e.getId().equals(entity.getId())); // replace if present
        int idx = Collections.binarySearch(list, entity, comparator);
        list.add(idx >= 0 ? idx : -idx - 1, entity);
        return entity;
    }
    @Override public Optional<T> findById(ID id) {
        Validator.requireNonNull(id, "id");
        return list.stream().filter(e -> e.getId().equals(id)).findFirst();
    }
    @Override public List<T> findAll() { return Collections.unmodifiableList(new ArrayList<>(list)); }

    /** First n entities in sorted order (e.g. "top 3 students"). */
    public List<T> findTop(int n) {
        Validator.requirePositive(n, "n");
        return new ArrayList<>(list.subList(0, Math.min(n, list.size())));
    }
    @Override public boolean deleteById(ID id) {
        Validator.requireNonNull(id, "id");
        return list.removeIf(e -> e.getId().equals(id));
    }
    @Override public boolean existsById(ID id) { return findById(id).isPresent(); }
    @Override public int count() { return list.size(); }
    @Override public void clear() { list.clear(); }
}
