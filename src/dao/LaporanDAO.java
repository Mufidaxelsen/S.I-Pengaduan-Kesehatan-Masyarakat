package dao;

import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LaporanDAO {

    public List<Object[]> getLaporanJoin(String statusFilter, String urgensiFilter, String keyword) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT " +
            "  p.id_pengaduan, " +
            "  p.tanggal_lapor, " +
            "  u_pelapor.nama_lengkap AS nama_pelapor, " +
            "  k.nama_kategori, " +
            "  k.tingkat_urgensi, " +
            "  f.nama_faskes, " +
            "  p.judul_laporan, " +
            "  p.status, " +
            "  COALESCE(u_petugas.nama_lengkap, 'Belum Ditangani') AS nama_petugas, " +
            "  COALESCE(tl.catatan_penanganan, '-') AS catatan_penanganan " +
            "FROM pengaduan p " +
            "INNER JOIN users u_pelapor ON p.id_user = u_pelapor.id_user " +
            "INNER JOIN kategori_pengaduan k ON p.id_kategori = k.id_kategori " +
            "INNER JOIN fasilitas_kesehatan f ON p.id_faskes = f.id_faskes " +
            "LEFT JOIN tindak_lanjut tl ON p.id_pengaduan = tl.id_pengaduan " +
            "LEFT JOIN users u_petugas ON tl.id_petugas = u_petugas.id_user " +
            "WHERE 1=1 "
        );

        List<Object> params = new ArrayList<>();

        if (statusFilter != null && !"SEMUA".equalsIgnoreCase(statusFilter)) {
            sql.append("AND p.status = ? ");
            params.add(statusFilter);
        }

        if (urgensiFilter != null && !"SEMUA".equalsIgnoreCase(urgensiFilter)) {
            sql.append("AND k.tingkat_urgensi = ? ");
            params.add(urgensiFilter);
        }

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append("AND (p.judul_laporan ILIKE ? OR f.nama_faskes ILIKE ? OR u_pelapor.nama_lengkap ILIKE ?) ");
            String pola = "%" + keyword.trim() + "%";
            params.add(pola);
            params.add(pola);
            params.add(pola);
        }

        sql.append("ORDER BY p.tanggal_lapor DESC, p.id_pengaduan DESC");

        List<Object[]> rows = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    rows.add(new Object[]{
                        rs.getInt("id_pengaduan"),
                        rs.getDate("tanggal_lapor"),
                        rs.getString("nama_pelapor"),
                        rs.getString("nama_kategori"),
                        rs.getString("tingkat_urgensi"),
                        rs.getString("nama_faskes"),
                        rs.getString("judul_laporan"),
                        rs.getString("status"),
                        rs.getString("nama_petugas"),
                        rs.getString("catatan_penanganan")
                    });
                }
            }
        }
        return rows;
    }
}