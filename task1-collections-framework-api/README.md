# [Day 2] Collections Framework API

Custom, generic in-memory repositories built on three Java collection types.

| Repository | Backing collection | Characteristics |
|---|---|---|
| `MapRepository<T, ID>` | `LinkedHashMap` | O(1) lookup by id, insertion order, saving an existing id updates it |
| `SetRepository<T, ID>` | `LinkedHashSet` | Enforces uniqueness through `equals`/`hashCode`; duplicate saves are rejected |
| `SortedListRepository<T, ID>` | `ArrayList` + binary search | Always sorted by a `Comparator`; supports `findTop(n)` |

All implement the generic `Repository<T extends Identifiable<ID>, ID>` interface
(`save`, `findById`, `findAll`, `deleteById`, `existsById`, `count`, `clear`).

## Input validation (Level 2)
Every public method checks its input and throws `InvalidInputException` with a clear message, e.g.

```
[Blank name]            -> 'name' must not be empty.
[Non-numeric id (text)] -> 'id' must be a whole number, but got 'abc'.
[GPA out of range]      -> 'gpa' must be between 0.0 and 10.0, but got 42.0.
[Duplicate in set]      -> An entity with id 1 already exists.
```

## Project layout
```
src/main/java/com/example/collections
├── Main.java                  demo (valid + invalid input)
├── exception/InvalidInputException.java
├── model/{Identifiable,Student}.java
├── repository/{Repository,MapRepository,SetRepository,SortedListRepository}.java
└── util/Validator.java
```

## Run
Requires Java 17+.
```bash
mvn compile exec:java
# or without Maven:
javac -d out $(find src -name "*.java") && java -cp out com.example.collections.Main
```

## Design notes
- `Student` equality is by `id` only, so a `Set` treats two students with the same id as duplicates.
- `SortedListRepository` inserts via `Collections.binarySearch`, so ordering is maintained without re-sorting.
- `findAll()` returns copies, so callers cannot mutate repository internals.
