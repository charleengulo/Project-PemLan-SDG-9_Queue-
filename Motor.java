public class Motor extends Kendaraan {

  // Tarif parkir khusus Motor
  private static final double TARIF_MINIMUM = 2000.0; // Minimum 1 jam
  private static final double TARIF_DENDA_JAM = 1000.0; // Setiap 30 menit kelebihan

  public Motor(String platNomor, String merek) {
    super(platNomor, merek);
  }

  @Override
  public double hitungBiaya(long menitParkir) {
    if (menitParkir <= 60) {
      return TARIF_MINIMUM;
    }

    long kelebihan = menitParkir - 60;
    long blok = (long) Math.ceil(kelebihan / 30.0);

    return TARIF_MINIMUM + (blok * TARIF_DENDA_JAM);
  }

  @Override
  public String getJenis() {
    return "MOTOR";
  }
}