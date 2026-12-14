public class Mahasiswa extends Pengguna implements Notifikasi {
    public Mahasiswa(String id, String nama) {
        super(id, nama);
    }

    @Override public String getJenis() { return "Mahasiswa"; }
    @Override public double getDiskon() { return 0.20; }

    @Override
    public void kirimPengingat() {
        System.out.println("[Notifikasi] Halo " + getNama() + ", ingat mengembalikan sepeda tepat waktu.");
    }
}
