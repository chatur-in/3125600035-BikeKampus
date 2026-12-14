public abstract class Kendaraan {
    private final String kode;
    private boolean tersedia = true;

    public Kendaraan(String kode) {
        this.kode = kode;
    }

    public String getKode() { return kode; }
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }

    public abstract String getJenis();
    public abstract double getTarifPerJam();

    // Memanggil getTarifPerJam() yang di-dispatch sesuai objek sebenarnya
    public double hitungBiaya(int jam) {
        return getTarifPerJam() * jam;
    }

    @Override
    public String toString() {
        return getJenis() + " " + kode + (tersedia ? " [tersedia]" : " [disewa]");
    }
}