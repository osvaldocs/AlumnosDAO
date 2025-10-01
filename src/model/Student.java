package model;

public class Student extends Person {

    // 1. Constructor vacío
    public Student() {
        super();
    }

    // 2. Constructor sin id (para insertar en BD)
    public Student(String name, int age) {
        super(name, age);
    }

    // 3. Constructor con id (cuando viene de la BD)
    public Student(int id, String name, int age) {
        super(id, name, age);
    }

    @Override
    public String toString() {
        return "Student{id=" + getId() +
                ", name='" + getName() + "'" +
                ", age=" + getAge() + "}";
    }
}
