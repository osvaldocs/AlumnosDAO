package dao.impl;

import config.DBConnection;
import dao.CRUDDAO;
import model.Student;
import model.Subject;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class SubjectDao implements CRUDDAO<Subject> {
    @Override
    public void add(Subject obj) {
        String sql = "INSERT INTO Subjects (name, professor_id) VALUES (?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, obj.getName());
            stmt.setInt(2, obj.getProfessor().getId());


            int rowsInserted = stmt.executeUpdate();

            if (rowsInserted > 0) {
                try ( ResultSet keys = stmt.getGeneratedKeys()) {
                    if (keys.next()) {
                        int generatedId = keys.getInt(1);
                        obj.setId(generatedId);
                    }
                }
            }
            JOptionPane.showMessageDialog(null, "Subject added correctly.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error adding subject: " + e.getMessage() );
        }
    }

    @Override
    public Subject findById(int id) {

        String sql = "SELECT * FROM subjects WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Subject subject = new Subject();
                subject.setId(rs.getInt("id"));
                subject.setName(rs.getString("name"));
                subject.setProfessor();

                return subject;
            } else return null;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error finding student by ID: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Subject> findAll() {
        return List.of();
    }

    @Override
    public void update(Subject obj) {

    }

    @Override
    public void delete(int id) {

    }
}
