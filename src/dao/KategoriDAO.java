
package dao;

import database.DatabaseConnection;
import model.KategoriPengaduan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KategoriDAO {

    // Mengambil seluruh data kategori
    public List<KategoriPengaduan> getAll() {
        List<KategoriPengaduan> daftar = new ArrayList<>();

        String sql = "SELECT * FROM kategori_pengaduan ORDER BY id_kategori";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                KategoriPengaduan kategori = new KategoriPengaduan();

                kategori.setIdKategori(rs.getInt("id_kategori"));
                kategori.setNamaKategori(rs.getString("nama_kategori"));
                kategori.setTingkatUrgensi(rs.getString("tingkat_urgensi"));

                daftar.add(kategori);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data kategori: " + e.getMessage());
        }

        return daftar;
    }

    // Menambahkan kategori
    public boolean insert(KategoriPengaduan kategori) {
        String sql = "INSERT INTO kategori_pengaduan "
                + "(nama_kategori, tingkat_urgensi) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            ps.setString(2, kategori.getTingkatUrgensi());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan kategori: " + e.getMessage());
            return false;
        }
    }

    // Mengubah kategori
    public boolean update(KategoriPengaduan kategori) {
        String sql = "UPDATE kategori_pengaduan "
                + "SET nama_kategori = ?, tingkat_urgensi = ? "
                + "WHERE id_kategori = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            ps.setString(2, kategori.getTingkatUrgensi());
            ps.setInt(3, kategori.getIdKategori());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah kategori: " + e.getMessage());
            return false;
        }
    }

    // Menghapus kategori
    public boolean delete(int idKategori) {
        String sql = "DELETE FROM kategori_pengaduan WHERE id_kategori = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKategori);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus kategori: " + e.getMessage());
            return false;
        }
    }
}
