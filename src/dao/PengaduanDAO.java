package dao;

import model.Pengaduan;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PengaduanDAO implements CrudRepository<Pengaduan> {

    @Override
    public boolean insert(Pengaduan p) throws SQLException {
        String sql = "INSERT INTO pengaduan (id_user, id_kategori, id_faskes, judul_laporan, deskripsi, tanggal_lapor, status) " +
                     "VALUES (?, ?, ?, ?, ?, CURRENT_DATE, ?)";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, p.getIdUser());
            stmt.setInt(2, p.getIdKategori());
            stmt.setInt(3, p.getIdFaskes());
            stmt.setString(4, p.getJudulLaporan());
            stmt.setString(5, p.getDeskripsi());
            stmt.setString(6, p.getStatus() != null ? p.getStatus() : "MENUNGGU");
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(Pengaduan p) throws SQLException {
        String sql = "UPDATE pengaduan SET id_kategori = ?, id_faskes = ?, judul_laporan = ?, deskripsi = ?, status = ? " +
                     "WHERE id_pengaduan = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, p.getIdKategori());
            stmt.setInt(2, p.getIdFaskes());
            stmt.setString(3, p.getJudulLaporan());
            stmt.setString(4, p.getDeskripsi());
            stmt.setString(5, p.getStatus());
            stmt.setInt(6, p.getIdPengaduan());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM pengaduan WHERE id_pengaduan = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public List<Pengaduan> getAll() throws SQLException {
        String sql = "SELECT p.*, u.nama_lengkap, k.nama_kategori, f.nama_faskes " +
                     "FROM pengaduan p " +
                     "INNER JOIN users u ON p.id_user = u.id_user " +
                     "INNER JOIN kategori_pengaduan k ON p.id_kategori = k.id_kategori " +
                     "INNER JOIN fasilitas_kesehatan f ON p.id_faskes = f.id_faskes " +
                     "ORDER BY p.id_pengaduan DESC";
        List<Pengaduan> list = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }

    @Override
    public List<Pengaduan> search(String keyword) throws SQLException {
        String sql = "SELECT p.*, u.nama_lengkap, k.nama_kategori, f.nama_faskes " +
                     "FROM pengaduan p " +
                     "INNER JOIN users u ON p.id_user = u.id_user " +
                     "INNER JOIN kategori_pengaduan k ON p.id_kategori = k.id_kategori " +
                     "INNER JOIN fasilitas_kesehatan f ON p.id_faskes = f.id_faskes " +
                     "WHERE p.judul_laporan ILIKE ? OR p.status ILIKE ? OR f.nama_faskes ILIKE ? " +
                     "ORDER BY p.id_pengaduan DESC";
        List<Pengaduan> list = new ArrayList<>();
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            String pola = "%" + keyword + "%";
            stmt.setString(1, pola);
            stmt.setString(2, pola);
            stmt.setString(3, pola);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSet(rs));
                }
            }
        }
        return list;
    }

    private Pengaduan mapResultSet(ResultSet rs) throws SQLException {
        Pengaduan p = new Pengaduan();
        p.setIdPengaduan(rs.getInt("id_pengaduan"));
        p.setIdUser(rs.getInt("id_user"));
        p.setIdKategori(rs.getInt("id_kategori"));
        p.setIdFaskes(rs.getInt("id_faskes"));
        p.setJudulLaporan(rs.getString("judul_laporan"));
        p.setDeskripsi(rs.getString("deskripsi"));
        p.setTanggalLapor(rs.getDate("tanggal_lapor"));
        p.setStatus(rs.getString("status"));
        p.setNamaPelapor(rs.getString("nama_lengkap"));
        p.setNamaKategori(rs.getString("nama_kategori"));
        p.setNamaFaskes(rs.getString("nama_faskes"));
        return p;
    }

    // Helper untuk mengambil daftar Kategori (ID -> Nama) untuk JComboBox
    public Map<Integer, String> getKategoriMap() throws SQLException {
        Map<Integer, String> map = new LinkedHashMap<>();
        String sql = "SELECT id_kategori, nama_kategori FROM kategori_pengaduan ORDER BY id_kategori";
        Connection conn = DatabaseConnection.getConnection();
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                map.put(rs.getInt("id_kategori"), rs.getString("nama_kategori"));
            }
        }
        return map;
    }

    // Helper untuk mengambil daftar Faskes (ID -> Nama) untuk JComboBox
    public Map<Integer, String> getFaskesMap() throws SQLException {
        Map<Integer, String> map = new LinkedHashMap<>();
        String sql = "SELECT id_faskes, nama_faskes FROM fasilitas_kesehatan ORDER BY id_faskes";
        Connection conn = DatabaseConnection.getConnection();
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                map.put(rs.getInt("id_faskes"), rs.getString("nama_faskes"));
            }
        }
        return map;
    }
}