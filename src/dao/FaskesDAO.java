package dao;

import database.DatabaseConnection;
import model.FasilitasKesehatan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FaskesDAO {

    // Menampilkan seluruh data fasilitas kesehatan
    public List<FasilitasKesehatan> getAll() {
        List<FasilitasKesehatan> daftar = new ArrayList<>();

        String sql = "SELECT * FROM fasilitas_kesehatan ORDER BY id_faskes";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                FasilitasKesehatan faskes = new FasilitasKesehatan();

                faskes.setIdFaskes(rs.getInt("id_faskes"));
                faskes.setNamaFaskes(rs.getString("nama_faskes"));
                faskes.setJenisFaskes(rs.getString("jenis_faskes"));
                faskes.setAlamat(rs.getString("alamat"));

                daftar.add(faskes);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data faskes: " + e.getMessage());
        }

        return daftar;
    }

    // Menambahkan fasilitas kesehatan
    public boolean insert(FasilitasKesehatan faskes) {
        String sql = "INSERT INTO fasilitas_kesehatan "
                + "(nama_faskes, jenis_faskes, alamat) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, faskes.getNamaFaskes());
            ps.setString(2, faskes.getJenisFaskes());
            ps.setString(3, faskes.getAlamat());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan faskes: " + e.getMessage());
            return false;
        }
    }

    // Mengubah fasilitas kesehatan
    public boolean update(FasilitasKesehatan faskes) {
        String sql = "UPDATE fasilitas_kesehatan "
                + "SET nama_faskes = ?, jenis_faskes = ?, alamat = ? "
                + "WHERE id_faskes = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, faskes.getNamaFaskes());
            ps.setString(2, faskes.getJenisFaskes());
            ps.setString(3, faskes.getAlamat());
            ps.setInt(4, faskes.getIdFaskes());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah faskes: " + e.getMessage());
            return false;
        }
    }

    // Menghapus fasilitas kesehatan
    public boolean delete(int idFaskes) {
        String sql = "DELETE FROM fasilitas_kesehatan WHERE id_faskes = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idFaskes);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus faskes: " + e.getMessage());
            return false;
        }
    }
}
