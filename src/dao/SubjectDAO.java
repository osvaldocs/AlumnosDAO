package dao;

import model.Subject;
import java.util.List;

public interface SubjectDAO {
    void insert(Subject subject);
    void update(Subject subject);
    void delete(int id);
    Subject findById(int id);
    List<Subject> findAll();
}
