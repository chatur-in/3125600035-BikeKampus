import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static StasiunParkir stasiun = new StasiunParkir("Pos Parkir Kampus");
    static SistemPenyewaan sistem = new SistemPenyewaan(stasiun);
    static List<Pengguna> daftarPengguna = new ArrayList<>();
    static int nomorPengguna = 0;

    // ---------- utilitas tampilan dan input ----------
    static String rp(double nilai) {
        return "Rp" + String.format(Locale.US, "%,.0f", nilai).replace(',', '.');
    }

    static void garis() {
        System.out.println("===================================================");
    }

    static void judul(String teks) {
        System.out.println();
        garis();
        System.out.println(" " + teks);
        garis();
    }

    static String bacaTeks(String pesan) {
        System.out.print(pesan);
        return input.nextLine().trim();
    }

    static int bacaInt(String pesan) {
        try {
            return Integer.parseInt(bacaTeks(pesan));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static double bacaDouble(String pesan) {
        try {
            return Double.parseDouble(bacaTeks(pesan));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void printRincian(Transaksi t) {
        System.out.println("  Biaya sewa : " + rp(t.getBiayaSewa()));
        System.out.println("  Diskon     : -" + rp(t.getNominalDiskon()));
        System.out.println("  Denda      : +" + rp(t.getDenda()));
        System.out.println("  TOTAL      : " + rp(t.getTotal()));
    }

    // ---------- menu ----------
    static void tampilkanMenu() {
        judul("MENU BIKEKAMPUS");
        System.out.println("  1. Daftar pengguna baru");
        System.out.println("  2. Lihat daftar sepeda");
        System.out.println("  3. Sewa sepeda");
        System.out.println("  4. Kembalikan sepeda");
        System.out.println("  5. Bayar");
        System.out.println("  6. Lihat riwayat transaksi");
        System.out.println("  7. Kirim pengingat");
        System.out.println("  0. Keluar");
    }

    public static void main(String[] args) {
        judul("BIKEKAMPUS: SISTEM PENYEWAAN SEPEDA KAMPUS");

        stasiun.tambahKendaraan(SepedaFactory.buat("biasa", "SB-01"));
        stasiun.tambahKendaraan(SepedaFactory.buat("biasa", "SB-02"));
        stasiun.tambahKendaraan(SepedaFactory.buat("listrik", "SL-01"));
        stasiun.tambahKendaraan(SepedaFactory.buat("listrik", "SL-02"));

        int pilihan;
        do {
            tampilkanMenu();
            pilihan = bacaInt("Pilih menu: ");
            switch (pilihan) {
                case 1: daftarBaru(); break;
                case 2: lihatSepeda(); break;
                case 3: sewa(); break;
                case 4: kembalikan(); break;
                case 5: bayar(); break;
                case 6: riwayat(); break;
                case 7: sistem.kirimPengingatSemua(); break;
                case 0: System.out.println("\nTerima kasih. Program selesai."); break;
                default: System.out.println("Menu tidak dikenal, coba lagi.");
            }
        } while (pilihan != 0);

        input.close();
    }

    // ---------- fitur ----------
    static void daftarBaru() {
        String nama = bacaTeks("Nama pengguna: ");
        if (nama.isEmpty()) {
            System.out.println("Nama tidak boleh kosong.");
            return;
        }
        System.out.println("Jenis pengguna:");
        System.out.println("  1. Mahasiswa (diskon 20%)");
        System.out.println("  2. Umum (tanpa diskon)");
        int jenis = bacaInt("Pilih jenis (1/2): ");

        String id = String.format("P%03d", nomorPengguna + 1);
        Pengguna p;
        if (jenis == 1) {
            p = new Mahasiswa(id, nama);
        } else if (jenis == 2) {
            p = new Umum(id, nama);
        } else {
            System.out.println("Jenis tidak valid.");
            return;
        }
        nomorPengguna++;
        daftarPengguna.add(p);
        sistem.daftarPengguna(p);
        System.out.println("Berhasil. " + p);
    }

    static void lihatSepeda() {
        judul("DAFTAR SEPEDA");
        for (Kendaraan k : stasiun.getSemuaKendaraan()) {
            String status = k.isTersedia() ? "tersedia" : "sedang disewa";
            System.out.println("  " + k.getKode() + "  " + k.getJenis()
                    + "  " + rp(k.getTarifPerJam()) + "/jam  [" + status + "]");
        }
    }

    static Pengguna pilihPengguna() {
        if (daftarPengguna.isEmpty()) {
            System.out.println("Belum ada pengguna. Daftarkan dulu lewat menu 1.");
            return null;
        }
        System.out.println("Pilih pengguna:");
        for (int i = 0; i < daftarPengguna.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + daftarPengguna.get(i));
        }
        int no = bacaInt("Nomor pengguna: ");
        if (no < 1 || no > daftarPengguna.size()) {
            System.out.println("Nomor tidak valid.");
            return null;
        }
        return daftarPengguna.get(no - 1);
    }

    static void sewa() {
        Pengguna p = pilihPengguna();
        if (p == null) return;

        lihatSepeda();
        String kode = bacaTeks("Kode sepeda yang ingin disewa: ");
        int durasi = bacaInt("Durasi sewa (jam): ");
        if (durasi <= 0) {
            System.out.println("Durasi harus minimal 1 jam.");
            return;
        }
        try {
            Transaksi t = sistem.sewa(p, kode, durasi);
            System.out.println("Berhasil disewa. Kode transaksi: " + t.getKode());
        } catch (RuntimeException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    static Transaksi pilihTransaksi(String statusDicari) {
        List<Transaksi> kandidat = new ArrayList<>();
        for (Transaksi t : sistem.getRiwayat()) {
            if (t.getStatus().equals(statusDicari)) kandidat.add(t);
        }
        if (kandidat.isEmpty()) {
            System.out.println("Tidak ada transaksi yang bisa dipilih untuk langkah ini.");
            return null;
        }
        System.out.println("Pilih transaksi:");
        for (int i = 0; i < kandidat.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + kandidat.get(i).getKode()
                    + " | " + kandidat.get(i).getPengguna().getNama()
                    + " | " + kandidat.get(i).getKendaraan().getKode());
        }
        int no = bacaInt("Nomor transaksi: ");
        if (no < 1 || no > kandidat.size()) {
            System.out.println("Nomor tidak valid.");
            return null;
        }
        return kandidat.get(no - 1);
    }

    static void kembalikan() {
        Transaksi t = pilihTransaksi("DISEWA");
        if (t == null) return;

        int terlambat = bacaInt("Terlambat berapa jam? (0 jika tepat waktu): ");
        if (terlambat < 0) {
            System.out.println("Jumlah jam tidak valid.");
            return;
        }
        sistem.kembalikan(t, terlambat);
        System.out.println("\nSepeda " + t.getKendaraan().getKode() + " dikembalikan. Rincian:");
        printRincian(t);
        System.out.println("Silakan lakukan pembayaran lewat menu 5.");
    }

    static void bayar() {
        Transaksi t = pilihTransaksi("SELESAI");
        if (t == null) return;

        System.out.println("Total tagihan : " + rp(t.getTotal()));
        System.out.println("Sudah dibayar : " + rp(t.getDibayar()));
        System.out.println("Sisa tagihan  : " + rp(t.getSisa()));

        double jumlah = bacaDouble("Jumlah pembayaran: ");
        if (jumlah <= 0) {
            System.out.println("Jumlah pembayaran tidak valid.");
            return;
        }
        double sisaSebelum = t.getSisa();
        boolean lunas = sistem.bayar(t, jumlah);
        if (lunas) {
            System.out.println("Pembayaran diterima. Status: LUNAS");
            if (jumlah > sisaSebelum) {
                System.out.println("Kembalian: " + rp(jumlah - sisaSebelum));
            }
        } else {
            System.out.println("Pembayaran diterima. Sisa tagihan: " + rp(t.getSisa()));
        }
    }

    static void riwayat() {
        judul("RIWAYAT TRANSAKSI");
        if (sistem.getRiwayat().isEmpty()) {
            System.out.println("  Belum ada transaksi.");
            return;
        }
        for (Transaksi t : sistem.getRiwayat()) {
            System.out.println("  " + t.getKode() + " | " + t.getPengguna().getNama()
                    + " | " + t.getKendaraan().getKode()
                    + " | " + t.getDurasiJam() + " jam"
                    + " | total " + rp(t.getTotal())
                    + " | dibayar " + rp(t.getDibayar())
                    + " | " + t.getStatus());
        }
    }
}