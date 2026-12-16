package model;

import java.sql.Date;

public class TindakLanjut {

    private int idTindakLanjut;
    private int idPengaduan;
    private int idPetugas;
    private String catatanPenanganan;
    private Date tanggalTindakLanjut;

    public TindakLanjut() {
    }

    public int getIdTindakLanjut() {
        return idTindakLanjut;
    }

    public void setIdTindakLanjut(int idTindakLanjut) {
        this.idTindakLanjut = idTindakLanjut;
    }

    public int getIdPengaduan() {
        return idPengaduan;
    }

    public void setIdPengaduan(int idPengaduan) {
        this.idPengaduan = idPengaduan;
    }

    public int getIdPetugas() {
        return idPetugas;
    }

    public void setIdPetugas(int idPetugas) {
        this.idPetugas = idPetugas;
    }

    public String getCatatanPenanganan() {
        return catatanPenanganan;
    }

    public void setCatatanPenanganan(String catatanPenanganan) {
        this.catatanPenanganan = catatanPenanganan;
    }

    public Date getTanggalTindakLanjut() {
        return tanggalTindakLanjut;
    }

    public void setTanggalTindakLanjut(Date tanggalTindakLanjut) {
        this.tanggalTindakLanjut = tanggalTindakLanjut;
    }
}
