public class SepedaListrik extends Kendaraan {
    public SepedaListrik(String kode) {
        super(kode);
    }

    @Override public String getJenis() { return "Sepeda Listrik"; }
    @Override public double getTarifPerJam() { return 10000; }
}