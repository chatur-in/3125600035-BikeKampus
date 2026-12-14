import java.util.ArrayList;
import java.util.List;

public class StasiunParkir {
    private final String nama;
    private final List<Kendaraan> daftarKendaraan = new ArrayList<>();

    public StasiunParkir(String nama) {
        this.nama = nama;
    }

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
    }

    public Kendaraan cariKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKode().equalsIgnoreCase(kode)) return k;
        }
        return null;
    }

    public List<Kendaraan> getSemuaKendaraan() {
        return new ArrayList<>(daftarKendaraan);
    }

    public void tampilkanStatus() {
        System.out.println("Stasiun: " + nama);
        for (Kendaraan k : daftarKendaraan) {
            System.out.println("  - " + k);
        }
    }
}
