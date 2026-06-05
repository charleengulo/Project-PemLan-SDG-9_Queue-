public class Truk extends Kendaraan {

  private static final double TARIF_MINIMUM = 10000.0; // Rp 10.000/jam
  private static final double TARIF_DENDA_JAM = 5000.0; // Rp 5.000/30 menit kelebihan

  public Truk(String platNomor, String merek) {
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
    return "TRUK";
  }
}