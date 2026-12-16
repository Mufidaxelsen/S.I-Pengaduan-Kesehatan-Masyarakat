
package model;

public class FasilitasKesehatan {

    private int idFaskes;
    private String namaFaskes;

    // Konstruktor kosong
    public FasilitasKesehatan() {
    }

    // Konstruktor dengan parameter
    public FasilitasKesehatan(String namaFaskes) {
        this.namaFaskes = namaFaskes;
    }

    // Getter dan Setter
    public int getIdFaskes() {
        return idFaskes;
    }

    public void setIdFaskes(int idFaskes) {
        this.idFaskes = idFaskes;
    }

    public String getNamaFaskes() {
        return namaFaskes;
    }

    public void setNamaFaskes(String namaFaskes) {
        this.namaFaskes = namaFaskes;
    }

    @Override
    public String toString() {
        return namaFaskes;
    }
}
