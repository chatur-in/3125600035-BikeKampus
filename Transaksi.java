public class Transaksi implements Pembayaran {
    private static final double DENDA_PER_JAM = 5000;
    private static int nomorTerakhir = 0;

    private final String kode;
    private final Pengguna pengguna;
    private final Kendaraan kendaraan;
    private final int durasiJam;
    private int jamTerlambat = 0;
    private double dibayar = 0;
    private String status = "DISEWA";

    public Transaksi(Pengguna pengguna, Kendaraan kendaraan, int durasiJam) {
        this.kode = String.format("TRX-%03d", ++nomorTerakhir);
        this.pengguna = pengguna;
        this.kendaraan = kendaraan;
        this.durasiJam = durasiJam;
    }

    // Dipanggil saat sepeda dikembalikan
    public void selesaikan(int jamTerlambat) {
        this.jamTerlambat = jamTerlambat;
        this.status = "SELESAI";
    }

    public double getBiayaSewa() { return kendaraan.hitungBiaya(durasiJam); }
    public double getNominalDiskon() { return getBiayaSewa() * pengguna.getDiskon(); }
    public double getDenda() { return jamTerlambat * DENDA_PER_JAM; }

    public double getTotal() {
        return getBiayaSewa() - getNominalDiskon() + getDenda();
    }

    public double getSisa() {
        return Math.max(0, getTotal() - dibayar);
    }

    @Override
    public boolean bayar(double jumlah) {
        dibayar += jumlah;
        if (getSisa() <= 0) {
            status = "LUNAS";
        }
        return status.equals("LUNAS");
    }

    public String getKode() { return kode; }
    public Pengguna getPengguna() { return pengguna; }
    public Kendaraan getKendaraan() { return kendaraan; }
    public int getDurasiJam() { return durasiJam; }
    public int getJamTerlambat() { return jamTerlambat; }
    public double getDibayar() { return dibayar; }
    public String getStatus() { return status; }
}
