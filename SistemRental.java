import java.util.ArrayList;

public class SistemRental {
    private ArrayList<Kendaraan> daftarKendaraan;
    private ArrayList<Penyewa> daftarPenyewa;


    public SistemRental() {
        daftarKendaraan = new ArrayList<>();
        daftarPenyewa = new ArrayList<>();
    }

    public void isiDataDumy() {
        daftarKendaraan.add(new Mobil("Toyota", "Avanza", 2021, 4));
        daftarKendaraan.add(new Mobil("Honda", "Civic", 2022, 4));
        daftarKendaraan.add(new Motor("Yamaha", "NMAX", 2023, 2));
        daftarKendaraan.add(new Motor("Viar", "Karya", 2019, 3));
        daftarKendaraan.add(new Sepeda("Polygon", "Xtrada", 2023, "Gunung (MTB)"));
        daftarKendaraan.add(new Sepeda("United", "Fixie", 2020, "Balap"));
    }
    
    public void tambahMobil(String merk, String model, int tahun, int jumlahRoda) {
        if (tahun > 1900 && jumlahRoda > 0) {
            daftarKendaraan.add(new Mobil(merk, model, tahun, jumlahRoda));
            System.out.println("Mobil " + merk + " " + model + " berhasil ditambahkan.");
        } else {
            System.out.println("Gagal menambahkan mobil. Data tahun atau roda tidak valid.");
        }
    }
    
    public void tambahMotor(String merk, String model, int tahun, int jumlahRoda) {
        if (tahun > 1900 && jumlahRoda > 0) {
            daftarKendaraan.add(new Motor(merk, model, tahun, jumlahRoda));
            System.out.println("Motor " + merk + " " + model + " berhasil ditambahkan.");
        } else {
            System.out.println("Gagal menambahkan motor. Data tahun atau roda tidak valid.");
        }
    }
    
    public void tambahSepeda(String merk, String model, int tahun, String jenisSepeda) {
        if (tahun > 1900 && !jenisSepeda.trim().isEmpty()) {
            daftarKendaraan.add(new Sepeda(merk, model, tahun, jenisSepeda));
            System.out.println("Sepeda " + merk + " " + model + " berhasil ditambahkan.");
        } else {
            System.out.println("Gagal menambahkan sepeda. Data tahun atau jenis sepeda tidak valid.");
        }
    }
    
    public void tampilkanKendaraanTersedia() {
        System.out.println("=== DAFTAR KENDARAAN TERSEDIA ===");
        boolean adaData = false;

        for (Kendaraan k : daftarKendaraan) {
            if (k.isTersedia()) {
                System.out.println(k.getDeskripsiLengkap());
                adaData = true;
            }
        }
        
        if (!adaData) {
            System.out.println("Maaf, semua kendaraan sedang disewa.");
        }
        System.out.println("=================================\n");
    }

   
    public void sewaKendaraan(String namaPenyewa, int indexKendaraan) {
        if (indexKendaraan >= 0 && indexKendaraan < daftarKendaraan.size()) {
            Kendaraan k = daftarKendaraan.get(indexKendaraan);
            
            if (k.isTersedia()) {
                Penyewa p = new Penyewa(namaPenyewa, k);
                daftarPenyewa.add(p);
                System.out.println("BERHASIL: " + namaPenyewa + " menyewa " + k.getInfoDasar());
            } else {
                System.out.println("GAGAL: Kendaraan ini sedang disewa orang lain.");
            }
        } else {
            System.out.println("ERROR: Kendaraan tidak ditemukan (Index salah).");
        }
        System.out.println();
    }

    
    public void tampilkanDataPenyewa() {
        System.out.println("=== DATA PENYEWA SAAT INI ===");
        if (daftarPenyewa.isEmpty()) {
            System.out.println("Belum ada penyewa aktif.");
        } else {
            for (Penyewa p : daftarPenyewa) {
                System.out.println(p.getInfoSewa());
            }
        }
        System.out.println("=============================\n");
    }
}