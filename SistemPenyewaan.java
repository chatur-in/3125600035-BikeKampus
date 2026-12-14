import java.util.ArrayList;
import java.util.List;

public class SistemPenyewaan {
    private final StasiunParkir stasiun;
    private final List<Pengguna> daftarPengguna = new ArrayList<>();
    private final List<Transaksi> riwayat = new ArrayList<>();

    public SistemPenyewaan(StasiunParkir stasiun) {
        this.stasiun = stasiun;
    }

    // Alur 1: pendaftaran pengguna
    public void daftarPengguna(Pengguna p) {
        daftarPengguna.add(p);
    }

    // Alur 2: penyewaan sepeda
    public Transaksi sewa(Pengguna p, String kodeSepeda, int durasiJam) {
        if (!daftarPengguna.contains(p)) {
            throw new IllegalArgumentException("Pengguna belum terdaftar: " + p.getNama());
        }
        Kendaraan k = stasiun.cariKendaraan(kodeSepeda);
        if (k == null || !k.isTersedia()) {
            throw new IllegalStateException("Sepeda " + kodeSepeda + " tidak tersedia");
        }
        k.setTersedia(false);
        Transaksi t = new Transaksi(p, k, durasiJam);
        riwayat.add(t);
        return t;
    }

    // Alur 3: pengembalian dan pembayaran
    public void kembalikan(Transaksi t, int jamTerlambat) {
        t.selesaikan(jamTerlambat);
        t.getKendaraan().setTersedia(true);
    }

    public boolean bayar(Transaksi t, double jumlah) {
        return t.bayar(jumlah);
    }

    public void kirimPengingatSemua() {
        for (Pengguna p : daftarPengguna) {
            if (p instanceof Notifikasi) {
                ((Notifikasi) p).kirimPengingat();
            }
        }
    }

    public List<Transaksi> getRiwayat() {
        return new ArrayList<>(riwayat);
    }
}
