package model;

import java.sql.Date;

public class Pengaduan {
    private int idPengaduan;
    private int idUser;
    private int idKategori;
    private int idFaskes;
    private String judulLaporan;
    private String deskripsi;
    private Date tanggalLapor;
    private String status;

    // Atribut tambahan untuk menampung hasil JOIN saat tampil di JTable
    private String namaPelapor;
    private String namaKategori;
    private String namaFaskes;

    public Pengaduan() {}

    public Pengaduan(int idUser, int idKategori, int idFaskes, String judulLaporan, String deskripsi, String status) {
        this.idUser = idUser;
        this.idKategori = idKategori;
        this.idFaskes = idFaskes;
        this.judulLaporan = judulLaporan;
        this.deskripsi = deskripsi;
        this.status = status;
    }

    // Getter dan Setter (Encapsulation)
    public int getIdPengaduan() { return idPengaduan; }
    public void setIdPengaduan(int idPengaduan) { this.idPengaduan = idPengaduan; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public int getIdKategori() { return idKategori; }
    public void setIdKategori(int idKategori) { this.idKategori = idKategori; }

    public int getIdFaskes() { return idFaskes; }
    public void setIdFaskes(int idFaskes) { this.idFaskes = idFaskes; }

    public String getJudulLaporan() { return judulLaporan; }
    public void setJudulLaporan(String judulLaporan) { this.judulLaporan = judulLaporan; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public Date getTanggalLapor() { return tanggalLapor; }
    public void setTanggalLapor(Date tanggalLapor) { this.tanggalLapor = tanggalLapor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNamaPelapor() { return namaPelapor; }
    public void setNamaPelapor(String namaPelapor) { this.namaPelapor = namaPelapor; }

    public String getNamaKategori() { return namaKategori; }
    public void setNamaKategori(String namaKategori) { this.namaKategori = namaKategori; }

    public String getNamaFaskes() { return namaFaskes; }
    public void setNamaFaskes(String namaFaskes) { this.namaFaskes = namaFaskes; }
}