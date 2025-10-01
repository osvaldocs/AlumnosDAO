package dao;

import model.Student;
import java.util.List;

public interface StudentDAO {
    void insert(Student student);
    void update(Student student);
    void delete(int id);
    Student findById(int id);
    List<Student> findAll();
}
