package dao.impl;

import config.DBConnection;
import dao.CRUDDAO;
import model.Student;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO implements CRUDDAO<Student> {
    @Override
    public void add(Student obj) {

        String sql = "INSERT INTO students (name, age, clan) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, obj.getName());
            stmt.setInt(2, obj.getAge());
            stmt.setString(3, obj.getClan());

            int rowsInserted = stmt.executeUpdate();

            if (rowsInserted > 0) {
                try ( ResultSet keys = stmt.getGeneratedKeys()) {
                   if (keys.next()) {
                       int generatedId = keys.getInt(1);
                       obj.setId(generatedId);
                   }
                }
            }
            JOptionPane.showMessageDialog(null, "Student added correctly.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage() );
        }
    }

    @Override
    public Student findById(int id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
        PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setAge(rs.getInt("age"));
                student.setClan(rs.getString("clan"));

                return student;
            } else return null;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error finding student by ID: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Student> findAll() {

        List<Student> studentsList = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement stmt = connection.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setAge(rs.getInt("age"));
                student.setClan(rs.getString("clan"));

                studentsList.add(student);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
        return studentsList;
    }

    @Override
    public void update(Student obj) {

        boolean isUpdated = false;
        String sql = "UPDATE students SET name = ?, age = ?, clan = ? where id = ?";

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, obj.getName());
            stmt.setInt(2, obj.getAge());
            stmt.setString(3, obj.getClan());
            stmt.setInt(4, obj.getId());

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Student updated correctly.");
            } else JOptionPane.showMessageDialog(null, "No student found with the given ID.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, ": " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
            PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, id);
                int rowsDeleted = stmt.executeUpdate();

                if (rowsDeleted > 0) {
                    JOptionPane.showMessageDialog(null, "Student deleted succesfully.");
                } else JOptionPane.showMessageDialog(null, "No student was deleted.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error deleting student: " + e.getMessage());
        }
    }
}
