
package model;

public class FasilitasKesehatan {
    private int idFaskes;
    private String namaFaskes;
    private String jenisFaskes;
    private String alamat;

    public FasilitasKesehatan() {
    }

    public FasilitasKesehatan(String namaFaskes) {
        this.namaFaskes = namaFaskes;
    }

    public FasilitasKesehatan(String namaFaskes, String jenisFaskes, String alamat) {
        this.namaFaskes = namaFaskes;
        this.jenisFaskes = jenisFaskes;
        this.alamat = alamat;
    }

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

    public String getJenisFaskes() {
        return jenisFaskes;
    }

    public void setJenisFaskes(String jenisFaskes) {
        this.jenisFaskes = jenisFaskes;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    @Override
    public String toString() {
        return namaFaskes;
    }
}
