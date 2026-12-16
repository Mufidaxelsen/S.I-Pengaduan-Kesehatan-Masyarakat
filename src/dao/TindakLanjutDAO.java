
package dao;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.TindakLanjut;

public class TindakLanjutDAO {

    // Menampilkan seluruh tindak lanjut
    public List<TindakLanjut> getAll() {
        List<TindakLanjut> daftar = new ArrayList<>();

        String sql = "SELECT * FROM tindak_lanjut "
                + "ORDER BY tanggal_tindak_lanjut DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TindakLanjut tindak = new TindakLanjut();

                tindak.setIdTindakLanjut(rs.getInt("id_tindak_lanjut"));
                tindak.setIdPengaduan(rs.getInt("id_pengaduan"));
                tindak.setIdPetugas(rs.getInt("id_petugas"));
                tindak.setCatatanPenanganan(
                        rs.getString("catatan_penanganan"));
                tindak.setTanggalTindakLanjut(
                        rs.getDate("tanggal_tindak_lanjut"));

                daftar.add(tindak);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil tindak lanjut: " + e.getMessage());
        }

        return daftar;
    }

    // Menampilkan tindak lanjut berdasarkan ID pengaduan
    public List<TindakLanjut> getByPengaduan(int idPengaduan) {
        List<TindakLanjut> daftar = new ArrayList<>();

        String sql = "SELECT * FROM tindak_lanjut "
                + "WHERE id_pengaduan = ? "
                + "ORDER BY tanggal_tindak_lanjut DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPengaduan);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TindakLanjut tindak = new TindakLanjut();

                    tindak.setIdTindakLanjut(
                            rs.getInt("id_tindak_lanjut"));
                    tindak.setIdPengaduan(
                            rs.getInt("id_pengaduan"));
                    tindak.setIdPetugas(
                            rs.getInt("id_petugas"));
                    tindak.setCatatanPenanganan(
                            rs.getString("catatan_penanganan"));
                    tindak.setTanggalTindakLanjut(
                            rs.getDate("tanggal_tindak_lanjut"));

                    daftar.add(tindak);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari tindak lanjut: " + e.getMessage());
        }

        return daftar;
    }

    // Menambahkan tindak lanjut
    public boolean insert(TindakLanjut tindak) {
        String sql = "INSERT INTO tindak_lanjut "
                + "(id_pengaduan, id_petugas, catatan_penanganan) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, tindak.getIdPengaduan());
            ps.setInt(2, tindak.getIdPetugas());
            ps.setString(3, tindak.getCatatanPenanganan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan tindak lanjut: " + e.getMessage());
            return false;
        }
    }
}
