package com.example.collections.model;

import com.example.collections.util.Validator;
import java.util.Comparator;
import java.util.Objects;

/** Sample entity. Equality is based on id only, which is what lets a Set reject duplicates. */
public class Student implements Identifiable<Integer> {

    /** Natural ordering used by the sorted-list repository: highest GPA first, then name A-Z. */
    public static final Comparator<Student> BY_GPA_DESC_THEN_NAME =
            Comparator.comparingDouble(Student::getGpa).reversed()
                      .thenComparing(Student::getName, String.CASE_INSENSITIVE_ORDER);

    private final int id;
    private final String name;
    private final double gpa;

    public Student(int id, String name, double gpa) {
        this.id = Validator.requirePositive(id, "id");
        this.name = Validator.requireNonBlank(name, "name");
        this.gpa = Validator.requireInRange(gpa, 0.0, 10.0, "gpa");
    }

    /** Builds a Student from raw text (e.g. console or form input) with friendly error messages. */
    public static Student fromStrings(String id, String name, String gpa) {
        return new Student(Validator.parseInt(id, "id"), name, Validator.parseDouble(gpa, "gpa"));
    }

    @Override public Integer getId() { return id; }
    public String getName() { return name; }
    public double getGpa() { return gpa; }

    @Override public boolean equals(Object o) {
        return o instanceof Student s && s.id == id;
    }
    @Override public int hashCode() { return Objects.hash(id); }
    @Override public String toString() { return "Student{id=" + id + ", name='" + name + "', gpa=" + gpa + "}"; }
}
