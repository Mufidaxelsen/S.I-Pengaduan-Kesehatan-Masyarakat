package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Sesuaikan nama database, user, dan password PostgreSQL lokalmu
    private static final String URL = "jdbc:postgresql://localhost:5432/db_pengaduan_kesehatan";
    private static final String USER = "postgres";
    private static final String PASSWORD = "password_postgres_kamu";
    
    private static Connection connection = null;

    // Constructor private (Encapsulation) agar tidak bisa di-instansiasi sembarangan
    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver PostgreSQL JDBC tidak ditemukan! Pastikan JAR sudah ditambahkan.", e);
            }
        }
        return connection;
    }
}