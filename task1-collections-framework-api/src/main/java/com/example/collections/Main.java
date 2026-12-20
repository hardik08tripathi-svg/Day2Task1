package com.example.collections;

import com.example.collections.exception.InvalidInputException;
import com.example.collections.model.Student;
import com.example.collections.repository.*;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Repository<Student, Integer> mapRepo = new MapRepository<>();
        Repository<Student, Integer> setRepo = new SetRepository<>();
        SortedListRepository<Student, Integer> sortedRepo = new SortedListRepository<>(Student.BY_GPA_DESC_THEN_NAME);

        Student[] data = {
            new Student(1, "Asha", 8.6), new Student(2, "Ravi", 9.1),
            new Student(3, "Meera", 7.4), new Student(4, "Kabir", 9.1)
        };
        for (Student s : data) { mapRepo.save(s); setRepo.save(s); sortedRepo.save(s); }

        System.out.println("== Map repository (insertion order, O(1) lookup) ==");
        mapRepo.findAll().forEach(System.out::println);
        System.out.println("findById(2): " + mapRepo.findById(2).orElse(null));

        System.out.println("\n== Set repository (no duplicates) ==");
        System.out.println("count = " + setRepo.count());

        System.out.println("\n== Sorted list repository (GPA desc, then name) ==");
        sortedRepo.findAll().forEach(System.out::println);
        System.out.println("Top 2: " + sortedRepo.findTop(2));

        System.out.println("\n== Update re-sorts: Meera's GPA -> 9.5 ==");
        sortedRepo.save(new Student(3, "Meera", 9.5));
        System.out.println("Top 1: " + sortedRepo.findTop(1));

        System.out.println("\n== Invalid input handling ==");
        attempt("Duplicate in set",        () -> setRepo.save(new Student(1, "Clone", 5)));
        attempt("Blank name",              () -> new Student(9, "   ", 5));
        attempt("Negative id",             () -> new Student(-4, "Zed", 5));
        attempt("GPA out of range",        () -> new Student(9, "Zed", 42));
        attempt("Non-numeric id (text)",   () -> Student.fromStrings("abc", "Zed", "7"));
        attempt("Non-numeric gpa (text)",  () -> Student.fromStrings("9", "Zed", "high"));
        attempt("Null id lookup",          () -> mapRepo.findById(null));
        attempt("findTop(0)",              () -> sortedRepo.findTop(0));
    }

    private static void attempt(String label, Supplier<?> action) {
        try {
            action.get();
            System.out.println("[" + label + "] unexpectedly succeeded");
        } catch (InvalidInputException e) {
            System.out.println("[" + label + "] -> " + e.getMessage());
        }
    }
}
