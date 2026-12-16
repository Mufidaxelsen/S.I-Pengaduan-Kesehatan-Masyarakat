
package model;

public class KategoriPengaduan {

    private int idKategori;
    private String namaKategori;
    private String tingkatUrgensi;

    public KategoriPengaduan() {
    }

    public KategoriPengaduan(String namaKategori, String tingkatUrgensi) {
        this.namaKategori = namaKategori;
        this.tingkatUrgensi = tingkatUrgensi;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public String getTingkatUrgensi() {
        return tingkatUrgensi;
    }

    public void setTingkatUrgensi(String tingkatUrgensi) {
        this.tingkatUrgensi = tingkatUrgensi;
    }

    @Override
    public String toString() {
        return namaKategori;
    }
}
