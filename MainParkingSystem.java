import java.util.Scanner;

public class MainParkingSystem {

    public static void main(String[] args) {
        CustomQueue<Kendaraan> antrian = new CustomQueue<>();
        Scanner sc = new Scanner(System.in);
        boolean jalan = true;

        System.out.println("=== SISTEM PARKIR ===");

        while (jalan) {
            System.out.println("\nMenu:");
            System.out.println("1. Kendaraan Masuk");
            System.out.println("2. Kendaraan Keluar");
            System.out.println("3. Lihat Antrian");
            System.out.println("4. Cari Kendaraan");
            System.out.println("5. Keluar Program");
            System.out.print("Pilih menu: ");
            
            String pilihan = sc.nextLine();

            switch (pilihan) {
                case "1":
                    kendaraanMasuk(antrian, sc);
                    break;
                case "2":
                    kendaraanKeluar(antrian);
                    break;
                case "3":
                    tampilkanAntrian(antrian);
                    break;
                case "4":
                    cariKendaraan(antrian, sc);
                    break;
                case "5":
                    System.out.println("Program dimatikan.");
                    jalan = false;
                    break;
                default:
                    System.out.println("Menu salah, coba lagi!");
            }
        }
        sc.close();
    }

    static void kendaraanMasuk(CustomQueue<Kendaraan> antrian, Scanner sc) {
        System.out.print("Masukkan Plat Nomor: ");
        String plat = sc.nextLine();
        System.out.print("Masukkan Merek: ");
        String merek = sc.nextLine();
        
        System.out.println("Jenis Kendaraan: 1. Mobil | 2. Motor | 3. Truk");
        System.out.print("Pilih jenis (1/2/3): ");
        String jenis = sc.nextLine();

        Kendaraan k = null;
        if (jenis.equals("1")) {
            k = new Mobil(plat, merek);
        } else if (jenis.equals("2")) {
            k = new Motor(plat, merek);
        } else if (jenis.equals("3")) {
            k = new Truk(plat, merek);
        } else {
            System.out.println("Jenis tidak valid! Batal masuk.");
            return;
        }

        k.masuk();
        antrian.enqueue(k);
        System.out.println("Sukses masuk antrian.");
    }

    static void kendaraanKeluar(CustomQueue<Kendaraan> antrian) {
        try {
            Kendaraan k = antrian.dequeue();
            k.keluar();
            
            
            long menitParkir = 65; 
            double biaya = k.hitungBiaya(menitParkir);

            System.out.println("--- STRUK PARKIR ---");
            System.out.println("Plat Nomor : " + k.getPlatNomor());
            System.out.println("Durasi     : " + menitParkir + " menit");
            System.out.println("Biaya      : Rp " + biaya);
            System.out.println("--------------------");
        } catch (Exception e) {
            System.out.println("Antrian kosong! Tidak ada kendaraan.");
        }
    }

    static void tampilkanAntrian(CustomQueue<Kendaraan> antrian) {
        System.out.println("--- DAFTAR ANTRIAN ---");
        antrian.tampilkanAntrian();
    }

    static void cariKendaraan(CustomQueue<Kendaraan> antrian, Scanner sc) {
        System.out.print("Masukkan Plat Nomor yang dicari: ");
        String plat = sc.nextLine();
        int posisi = antrian.cariKendaraan(plat);
        
        if (posisi != -1) {
            System.out.println("Kendaraan " + plat + " ada di urutan ke-" + posisi);
        } else {
            System.out.println("Kendaraan tidak ditemukan dalam antrian.");
        }
    }
}