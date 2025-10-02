package model;

public class Student extends Person {

    String clan;
    // 1. Constructor vacío
    public Student() {
        super();
    }

    // 2. Constructor sin id (para insertar en BD)
    public Student(String name, int age, String clan) {
        super(name, age);
        this.clan = clan;
    }


    // 3. Constructor con id (cuando viene de la BD)
    public Student(int id, String name, int age, String clan) {
        super(id, name, age);
        this.clan = clan;
    }

    public String getClan() {
        return clan;
    }

    public void setClan(String clan) {
        this.clan = clan;
    }

    @Override
    public String toString() {
        return "Student{id=" + getId() +
                ", name='" + getName() + "'" +
                ", age=" + getAge() + "}";
    }
}
