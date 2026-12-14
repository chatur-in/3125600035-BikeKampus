public class SepedaBiasa extends Kendaraan {
    public SepedaBiasa(String kode) {
        super(kode);
    }

    @Override public String getJenis() { return "Sepeda Biasa"; }
    @Override public double getTarifPerJam() { return 5000; }
}