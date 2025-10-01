package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/school";
    private static final String USER = "root";  // tu usuario MySQL
    private static final String PASSWORD = "220319"; // tu contraseña MySQL

    private DBConnection() {
        // constructor privado para evitar instancias
    }

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar a la base de datos: " + e.getMessage());
            throw e;
        }
    }
}
