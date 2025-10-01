package model;

import java.time.LocalDate;

public class Enrollment {
    private int id;
    private int studentId; // FK a Student
    private int subjectId; // FK a Subject
    private LocalDate enrollmentDate;
    private Double grade;

    // 1. Constructor vacío
    public Enrollment() {
    }

    // 2. Constructor sin id (para insertar)
    public Enrollment(int studentId, int subjectId, LocalDate enrollmentDate, Double grade) {
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.enrollmentDate = enrollmentDate;
        this.grade = grade;
    }

    // 3. Constructor con id (cuando viene de BD)
    public Enrollment(int id, int studentId, int subjectId, LocalDate enrollmentDate, Double grade) {
        this.id = id;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.enrollmentDate = enrollmentDate;
        this.grade = grade;
    }

    // Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Double getGrade() {
        return grade;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Enrollment{id=" + id +
                ", studentId=" + studentId +
                ", subjectId=" + subjectId +
                ", enrollmentDate=" + enrollmentDate +
                ", grade=" + grade + "}";
    }
}
