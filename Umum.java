public class Umum extends Pengguna implements Notifikasi {
    public Umum(String id, String nama) {
        super(id, nama);
    }

    @Override public String getJenis() { return "Umum"; }
    @Override public double getDiskon() { return 0.0; }

    @Override
    public void kirimPengingat() {
        System.out.println("[Notifikasi] Halo " + getNama() + ", batas waktu pengembalian sepeda Anda segera tiba.");
    }
}
