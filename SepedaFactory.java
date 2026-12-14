public class SepedaFactory {
    private SepedaFactory() {}

    public static Kendaraan buat(String jenis, String kode) {
        switch (jenis.toLowerCase()) {
            case "biasa":   return new SepedaBiasa(kode);
            case "listrik": return new SepedaListrik(kode);
            default:
                throw new IllegalArgumentException("Jenis sepeda tidak dikenal: " + jenis);
        }
    }
}