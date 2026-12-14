# BikeKampus: Sistem Penyewaan Sepeda Kampus

## 1. Deskripsi Sistem
Mahasiswa dan dosen/umum dapat menyewa sepeda dari Pos Parkir Kampus, mengembalikannya, lalu membayar sesuai durasi. Tarif sepeda biasa Rp5.000/jam dan sepeda listrik Rp10.000/jam. Mahasiswa mendapat diskon 20%. Keterlambatan dikenakan denda Rp5.000/jam.

## 2. Proses Bisnis
1. **Pendaftaran pengguna**: pengguna didaftarkan sebagai Mahasiswa atau Umum.
2. **Penyewaan**: pengguna memilih sepeda yang tersedia, sistem membuat Transaksi dan mengubah status sepeda menjadi disewa.
3. **Pengembalian dan pembayaran**: sistem mencatat keterlambatan, menghitung total (diskon dan denda), lalu memproses pembayaran sampai lunas.

## 3. Desain Kelas (UML Class Diagram)

```mermaid
classDiagram
    direction TB

    class Pengguna {
        <<abstract>>
        -String id
        -String nama
        +getJenis() String*
        +getDiskon() double*
    }
    class Mahasiswa {
        +getDiskon() double
    }
    class Umum {
        +getDiskon() double
    }
    class Notifikasi {
        <<interface>>
        +kirimPengingat()*
    }
    class Pembayaran {
        <<interface>>
        +bayar(double) boolean*
    }
    class Kendaraan {
        <<abstract>>
        -String kode
        -boolean tersedia
        +getTarifPerJam() double*
        +hitungBiaya(int) double
    }
    class SepedaBiasa {
        +getTarifPerJam() double
    }
    class SepedaListrik {
        +getTarifPerJam() double
    }
    class SepedaFactory {
        <<factory>>
        +buat(String, String)$ Kendaraan
    }
    class Transaksi {
        -String kode
        -int durasiJam
        -int jamTerlambat
        -double dibayar
        -String status
        +selesaikan(int)
        +getTotal() double
        +bayar(double) boolean
    }
    class StasiunParkir {
        -String nama
        +tambahKendaraan(Kendaraan)
        +cariKendaraan(String) Kendaraan
    }
    class SistemPenyewaan {
        +daftarPengguna(Pengguna)
        +sewa(Pengguna, String, int) Transaksi
        +kembalikan(Transaksi, int)
        +bayar(Transaksi, double) boolean
        +kirimPengingatSemua()
    }
    class Main {
        +main(String[])$
    }

    Pengguna <|-- Mahasiswa
    Pengguna <|-- Umum
    Kendaraan <|-- SepedaBiasa
    Kendaraan <|-- SepedaListrik
    Notifikasi <|.. Mahasiswa
    Notifikasi <|.. Umum
    Pembayaran <|.. Transaksi
    SepedaFactory ..> Kendaraan : membuat
    StasiunParkir o-- "0..*" Kendaraan : aggregation
    SistemPenyewaan --> "1" StasiunParkir
    SistemPenyewaan o-- "0..*" Pengguna
    SistemPenyewaan *-- "0..*" Transaksi : composition
    Transaksi --> "1" Pengguna : association
    Transaksi --> "1" Kendaraan : association
    Main ..> SistemPenyewaan
    Main ..> SepedaFactory
```

Catatan: `*` pada method berarti abstract. Kardinalitas Transaksi terhadap Pengguna dan Kendaraan adalah association karena keduanya hidup mandiri; `SistemPenyewaan` memiliki `Transaksi` sebagai composition karena riwayat transaksi hanya ada melalui sistem.

## 4. Pemenuhan Persyaratan UAS

| Persyaratan | Implementasi |
|---|---|
| Jumlah class (min. 10) | 11 class: Pengguna, Mahasiswa, Umum, Kendaraan, SepedaBiasa, SepedaListrik, SepedaFactory, Transaksi, StasiunParkir, SistemPenyewaan, Main |
| Proses bisnis (min. 3) | Pendaftaran, penyewaan, pengembalian dan pembayaran (lihat `SistemPenyewaan`) |
| Encapsulation | Atribut `private`, akses melalui getter/setter |
| Inheritance | `Pengguna` → `Mahasiswa`/`Umum`; `Kendaraan` → `SepedaBiasa`/`SepedaListrik` |
| Abstract class | `Pengguna`, `Kendaraan` |
| Interface (min. 2) | `Notifikasi`, `Pembayaran` |
| Polymorphism | `Kendaraan.hitungBiaya()` memanggil `getTarifPerJam()` yang di-dispatch ke subclass; `Pengguna.getDiskon()` berbeda per subclass |
| Relationship | Inheritance, aggregation (`StasiunParkir`–`Kendaraan`), composition (`SistemPenyewaan`–`Transaksi`), association (`Transaksi`–`Pengguna`/`Kendaraan`) |
| Array/Collection | `ArrayList` untuk kendaraan, pengguna, dan riwayat transaksi |
| Design pattern | Factory Method pada `SepedaFactory` |
| Program dapat dijalankan | Lihat bagian 5 |

## 5. Implementasi dan Cara Menjalankan

```bash
javac *.java
java Main
```

Struktur file: satu file `.java` untuk setiap class/interface, berada di direktori yang sama tanpa package.

## 6. Pengujian

Hasil eksekusi `Main` (lihat `output.txt`):
- **Polymorphism**: sepeda biasa 2 jam = Rp10.000, sepeda listrik 2 jam = Rp20.000, dari method yang sama.
- **Penyewaan mahasiswa**: sewa 2 jam (Rp10.000), diskon 20% (Rp8.000), terlambat 1 jam (+Rp5.000), total Rp13.000, lunas dengan satu kali pembayaran.
- **Pembayaran bertahap**: sewa 3 jam sepeda listrik Rp30.000, dibayar Rp10.000 (belum lunas), lalu Rp20.000 (lunas).
- **Validasi**: sewa sepeda yang sedang disewa menghasilkan `IllegalStateException` dan ditangkap dengan benar.
- **Interface Notifikasi**: pengingat dikirim ke semua pengguna melalui referensi interface.
