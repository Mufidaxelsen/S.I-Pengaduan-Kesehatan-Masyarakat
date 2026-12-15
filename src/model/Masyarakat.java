package model;

public class Masyarakat extends User {

    public Masyarakat() {
        super();
        setRole("MASYARAKAT");
    }

    public Masyarakat(int idUser, String username, String password, String namaLengkap) {
        super(idUser, username, password, namaLengkap, "MASYARAKAT");
    }

    @Override
    public String getHakAkses() {
        return "AKSES_PELAPOR: Dapat membuat pengaduan baru dan memantau status laporan pribadi.";
    }

    @Override
    public String getLabelIdentitas() {
        return "Warga Pelapor: " + getNamaLengkap();
    }
}