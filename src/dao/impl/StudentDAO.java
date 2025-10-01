package dao.impl;

import dao.CRUDDAO;
import model.Student;

import java.util.List;

public class StudentDAO implements CRUDDAO<Student> {
    @Override
    public void add(Student obj) {

    }

    @Override
    public Student findById(int id) {
        return null;
    }

    @Override
    public List<Student> findAll() {
        return List.of();
    }

    @Override
    public void update(Student obj) {

    }

    @Override
    public void delete(int id) {

    }
}
