public class Penyewa {
    private String namaPenyewa;
    private Kendaraan kendaraanDisewa;

    public Penyewa(String namaPenyewa, Kendaraan kendaraan) {
        this.namaPenyewa = namaPenyewa;
        this.kendaraanDisewa = kendaraan;
        kendaraan.setTersedia(false); 
    }

    public String getInfoSewa() {
        return "Nama: " + namaPenyewa + " \n   --> Menyewa: " + kendaraanDisewa.getDeskripsiLengkap();
    }
}