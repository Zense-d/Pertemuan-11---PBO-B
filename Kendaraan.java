public abstract class Kendaraan {
    protected String merk;
    protected String model;
    protected int tahunProduksi;
    protected boolean tersedia; 

    public Kendaraan(String merk, String model, int tahunProduksi) {
        this.merk = merk;
        this.model = model;
        this.tahunProduksi = tahunProduksi;
        this.tersedia = true;
    }

    public void setTersedia(boolean status) {
        this.tersedia = status;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public String getInfoDasar() {
        return merk + " " + model + " (" + tahunProduksi + ")";
    }

    public abstract String getDeskripsiLengkap();
}