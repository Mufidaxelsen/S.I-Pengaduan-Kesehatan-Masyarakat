package model;

public class PetugasKesehatan extends User {

    public PetugasKesehatan() {
        super();
        setRole("PETUGAS");
    }

    public PetugasKesehatan(int idUser, String username, String password, String namaLengkap) {
        super(idUser, username, password, namaLengkap, "PETUGAS");
    }

    @Override
    public String getHakAkses() {
        return "AKSES_ADMIN: Dapat mengelola master data faskes/kategori, memproses pengaduan, dan mencetak laporan.";
    }

    @Override
    public String getLabelIdentitas() {
        return "Petugas Dinkes/Faskes: " + getNamaLengkap();
    }
}