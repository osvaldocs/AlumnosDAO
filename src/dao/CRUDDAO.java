package dao;


import java.util.List;

public interface CRUDDAO<T> {
    void add(T obj);
    T findById(int id);
    List<T> findAll();
    void update(T obj);
    void delete(int id);
}
