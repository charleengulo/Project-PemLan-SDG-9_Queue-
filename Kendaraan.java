import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Kendaraan implements IParkable {

  private String platNomor;
  private String merek;
  private LocalDateTime waktuMasuk;

  private static final DateTimeFormatter FORMATTER =
      DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

  public Kendaraan(String platNomor, String merek) {
    this.platNomor = platNomor;
    this.merek = merek;
  }

  public abstract double hitungBiaya(long menitParkir);

  public abstract String getJenis();

  @Override
  public void masuk() {
    this.waktuMasuk = LocalDateTime.now();

    System.out.println(
        "[MASUK] "
            + getJenis()
            + " | Plat: "
            + platNomor
            + " | Merek: "
            + merek
            + " | Waktu: "
            + waktuMasuk.format(FORMATTER)
    );
  }

  @Override
  public void keluar() {
    System.out.println(
        "[KELUAR] "
            + getJenis()
            + " | Plat: "
            + platNomor
            + " telah keluar dari parkiran."
    );
  }

  @Override
  public String getInfo() {
    String waktu =
        (waktuMasuk != null)
            ? waktuMasuk.format(FORMATTER)
            : "-";

    return String.format(
        "%-6s | Plat: %-10s | Merek: %-12s | Masuk: %s",
        getJenis(),
        platNomor,
        merek,
        waktu
    );
  }

  public String getPlatNomor() {
    return platNomor;
  }

  public String getMerek() {
    return merek;
  }

  public LocalDateTime getWaktuMasuk() {
    return waktuMasuk;
  }

  public void setWaktuMasuk(LocalDateTime wm) {
    this.waktuMasuk = wm;
  }
}