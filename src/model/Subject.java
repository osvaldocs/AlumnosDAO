package model;

public class Subject {
    private int id;
    private String name;
    private Professor professor;

    public Subject() {
    }

    public Subject(String name) {
        this.name = name;
    }

    public Subject(int id, String name, Professor professor) {
        this.id = id;
        this.name = name;
        this.professor = professor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    @Override
    public String toString() {
        return "Subject{id=" + id + ", name='" + name + "', professor='" +
                (professor != null ? professor.getName() : "Sin asignar") + "'}";
    }

}
