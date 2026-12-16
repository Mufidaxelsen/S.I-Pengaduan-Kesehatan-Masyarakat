package dao;

import model.Masyarakat;
import model.PetugasKesehatan;
import model.User;
import util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public User login(String username, String password) throws SQLException {
        String sql = "SELECT id_user, username, password, nama_lengkap, role FROM users WHERE username = ? AND password = ?";
        
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id_user");
                    String uname = rs.getString("username");
                    String pass = rs.getString("password");
                    String nama = rs.getString("nama_lengkap");
                    String role = rs.getString("role");

                    // Runtime Polymorphism: instansiasi subclass sesuai role dari database
                    if ("PETUGAS".equalsIgnoreCase(role)) {
                        return new PetugasKesehatan(id, uname, pass, nama);
                    } else if ("MASYARAKAT".equalsIgnoreCase(role)) {
                        return new Masyarakat(id, uname, pass, nama);
                    } else {
                        return null;
                    }
                }
            }
        }
        return null; // Login gagal
    }
}
