import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class ParkingSystem {
  private static final String GARIS  = "=".repeat(60);
  private static final String GARIS2 = "-".repeat(60);

  private static final NumberFormat RUPIAH =
      NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

  public static void main(String[] args) {

    // Struktur data utama
    CustomQueue<Kendaraan> antrian = new CustomQueue<>();
    Scanner sc = new Scanner(System.in);

    printBanner();

    boolean running = true;
    while (running) {
      printMenu();
      System.out.print("  Pilihan Anda: ");
      String pilihan = sc.nextLine().trim();

      switch (pilihan) {
        case "1" -> kendaraanMasuk(antrian, sc);
        case "2" -> kendaraanKeluar(antrian);
        case "3" -> tampilkanAntrian(antrian);
        case "4" -> cariKendaraan(antrian, sc);
        case "5" -> {
          System.out.println("\n  Terima kasih! Sistem parkir dimatikan.\n");
          running = false;
        }
        default -> System.out.println("\n  [!] Pilihan tidak valid. Coba lagi.\n");
      }
    }
    sc.close();
  }

  private static void kendaraanMasuk(CustomQueue<Kendaraan> antrian, Scanner sc) {
    System.out.println("\n" + GARIS);
    System.out.println("  KENDARAAN MASUK");
    System.out.println(GARIS);

    System.out.print("  Plat Nomor  : ");
    String plat = sc.nextLine().trim().toUpperCase();

    // Validasi plat tidak duplikat
    if (antrian.cariKendaraan(plat) != -1) {
      System.out.println("  [!] Plat " + plat + " sudah ada di dalam antrian parkir!\n");
      return;
    }

    System.out.print("  Merek       : ");
    String merek = sc.nextLine().trim();

    System.out.println("  Jenis Kendaraan:");
    System.out.println("    1. Mobil");
    System.out.println("    2. Motor");
    System.out.println("    3. Truk");
    System.out.print("  Pilih (1/2/3): ");
    String jenis = sc.nextLine().trim();

    // Polimorfisme
    Kendaraan kendaraan = switch (jenis) {
      case "1" -> new Mobil(plat, merek);
      case "2" -> new Motor(plat, merek);
      case "3" -> new Truk(plat, merek);
      default -> null;
    };

    if (kendaraan == null) {
      System.out.println("  [!] Jenis kendaraan tidak valid.\n");
      return;
    }

    // Mencatat waktu masuk dan menambahkan ke antrian
    kendaraan.masuk();
    antrian.enqueue(kendaraan);

    System.out.println("  [OK] Kendaraan berhasil masuk. Posisi antrian: " + antrian.getSize());
    System.out.println(GARIS + "\n");
  }

  private static void kendaraanKeluar(CustomQueue<Kendaraan> antrian) {
    System.out.println("\n" + GARIS);
    System.out.println("  KENDARAAN KELUAR");
    System.out.println(GARIS);

    if (antrian.isEmpty()) {
      System.out.println("  [!] Tidak ada kendaraan di dalam parkiran.\n");
      return;
    }

    // dequeue()
    Kendaraan k = antrian.dequeue();

    LocalDateTime waktuKeluar = LocalDateTime.now();
    LocalDateTime waktuMasuk = k.getWaktuMasuk();

    // Mengitung durasi parkir dalam menit
    long menitParkir = ChronoUnit.MINUTES.between(waktuMasuk, waktuKeluar);
    if (menitParkir == 0) menitParkir = 1; // Minimum 1 menit untuk demo

    double biaya = k.hitungBiaya(menitParkir);

    k.keluar();
    cetakStruk(k, waktuMasuk, waktuKeluar, menitParkir, biaya);

    System.out.println("  Sisa kendaraan di antrian: " + antrian.getSize());
    System.out.println(GARIS + "\n");
  }

  private static void tampilkanAntrian(CustomQueue<Kendaraan> antrian) {
    System.out.println("\n" + GARIS);
    System.out.println("  DAFTAR ANTRIAN PARKIR (" + antrian.getSize() + " kendaraan)");
    System.out.println(GARIS);
    antrian.tampilkanAntrian();
    System.out.println(GARIS + "\n");
  }

  private static void cariKendaraan(CustomQueue<Kendaraan> antrian, Scanner sc) {
    System.out.println("\n" + GARIS);
    System.out.println("  CARI KENDARAAN");
    System.out.println(GARIS);
    System.out.print("  Masukkan Plat Nomor: ");
    String plat = sc.nextLine().trim().toUpperCase();

    int posisi = antrian.cariKendaraan(plat);
    if (posisi == -1) {
      System.out.println("  [!] Kendaraan dengan plat " + plat + " tidak ditemukan.");
    } else {
      System.out.println("  [OK] Kendaraan ditemukan di posisi antrian ke-" + posisi);
    }
    System.out.println(GARIS + "\n");
  }

  private static void cetakStruk(
      Kendaraan k,
      LocalDateTime masuk,
      LocalDateTime keluar,
      long menit,
      double biaya
  ) {
    System.out.println(GARIS2);
    System.out.println("          *** STRUK PARKIR ***");
    System.out.println(GARIS2);
    System.out.printf("  Jenis     : %s%n", k.getJenis());
    System.out.printf("  Plat      : %s%n", k.getPlatNomor());
    System.out.printf("  Merek     : %s%n", k.getMerek());
    System.out.printf("  Masuk     : %s%n", masuk);
    System.out.printf("  Keluar    : %s%n", keluar);
    System.out.printf("  Durasi    : %d menit%n", menit);
    System.out.println(GARIS2);
    System.out.printf("  TOTAL BIAYA: %s%n", RUPIAH.format(biaya));
    System.out.println(GARIS2);
  }

  private static void printBanner() {
    System.out.println("\n" + GARIS);
    System.out.println("       SISTEM ANTRIAN PARKIR BERBASIS JAVA");
    System.out.println("       Implementasi OOP + CustomQueue (Linked List)");
    System.out.println("       SDGs 9 - Industri, Inovasi, dan Infrastruktur");
    System.out.println(GARIS + "\n");
  }

  private static void printMenu() {
    System.out.println(GARIS2);
    System.out.println("  MENU UTAMA");
    System.out.println(GARIS2);
    System.out.println("  1. Kendaraan Masuk (Enqueue)");
    System.out.println("  2. Kendaraan Keluar (Dequeue)");
    System.out.println("  3. Tampilkan Antrian");
    System.out.println("  4. Cari Kendaraan");
    System.out.println("  5. Keluar Program");
    System.out.println(GARIS2);
  }
}