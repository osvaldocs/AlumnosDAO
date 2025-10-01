package model;

import java.util.ArrayList;
import java.util.List;

public class Professor extends Person {
    private List<Subject> subjects = new ArrayList<>();

    public Professor() {
        super();
    }

    public Professor(int id, String name, int age, List<Subject> subjects) {
        super(id, name, age);
        this.subjects = subjects != null ? subjects : new ArrayList<>();
    }

        public Professor(String name, int age, List<Subject> subjects) {
            super(name, age);
            this.subjects = subjects != null ? subjects : new ArrayList<>();
        }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void addSubject(Subject subject) {
        if (subject != null && !subjects.contains(subject)) {
            subjects.add(subject);
            subject.setProfessor(this); // Mantener relación consistente
        }
    }

    @Override
    public String toString() {
        return "Professor{id=" + getId() +
                ", name='" + getName() + "'" +
                ", age=" + getAge() +
                ", subjects=" + subjects.stream().map(Subject::getName).toList() +
                "}";
    }
}
