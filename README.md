# BikeKampus: Sistem Penyewaan Sepeda Kampus

Project UAS Praktikum Pemrograman Berbasis Objek (PBO).

| | |
|---|---|
| **Nama** | Febrian Catur Wahyu Fibisono |
| **NRP** | 3125600035 |
| **Kelas** | 2 S.Tr. Teknik Informatika B |
| **Video demo** | https://youtu.be/99XieM1Kz98 |

---

## Deskripsi

BikeKampus adalah aplikasi berbasis teks (console) yang mensimulasikan penyewaan sepeda di lingkungan kampus. Pengguna dapat mendaftar sebagai mahasiswa atau pengguna umum, menyewa sepeda biasa atau sepeda listrik, mengembalikannya, lalu melakukan pembayaran sesuai tagihan.

### Aturan bisnis

| Aturan | Nilai |
|---|---|
| Tarif sepeda biasa | Rp5.000 per jam |
| Tarif sepeda listrik | Rp10.000 per jam |
| Diskon mahasiswa | 20% dari biaya sewa |
| Diskon pengguna umum | 0% |
| Denda keterlambatan | Rp5.000 per jam |

### Alur bisnis utama

1. **Pendaftaran pengguna**: pengguna dicatat sebagai mahasiswa atau umum.
2. **Penyewaan**: pengguna memilih sepeda yang tersedia, sistem membuat transaksi, dan status sepeda berubah menjadi disewa.
3. **Pengembalian dan pembayaran**: sistem menghitung biaya setelah diskon dan denda, lalu memproses pembayaran sampai lunas (bisa bertahap).

---

## Konsep OOP yang Diterapkan

| Konsep | Penerapan di proyek |
|---|---|
| Encapsulation | Atribut dibuat `private` dan diakses melalui getter atau setter |
| Inheritance | `Pengguna` → `Mahasiswa`, `Umum`; `Kendaraan` → `SepedaBiasa`, `SepedaListrik` |
| Abstract class | `Pengguna` dan `Kendaraan` |
| Interface | `Notifikasi` (diimplementasikan `Mahasiswa`, `Umum`) dan `Pembayaran` (diimplementasikan `Transaksi`) |
| Polymorphism | `Kendaraan.hitungBiaya()` memanggil `getTarifPerJam()` yang berbeda di tiap subclass (dynamic dispatch) |
| Dependency | `Main` menggunakan `SistemPenyewaan` dan `SepedaFactory` |
| Aggregation | `StasiunParkir` berisi banyak `Kendaraan` |
| Composition | `SistemPenyewaan` mengelola banyak `Transaksi` |
| Association | `Transaksi` terhubung dengan `Pengguna` dan `Kendaraan` |
| Design pattern | Factory Method pada `SepedaFactory` |
| Collection | `ArrayList` untuk daftar sepeda, pengguna, dan riwayat transaksi |

---

## Struktur Class

Program terdiri dari **11 class** dan **2 interface**.

| Nama | Jenis | Tanggung jawab |
|---|---|---|
| `Pengguna` | Abstract | Data dasar pengguna dan definisi diskon |
| `Mahasiswa` | Class (turunan `Pengguna`) | Pengguna mahasiswa dengan diskon 20% |
| `Umum` | Class (turunan `Pengguna`) | Pengguna umum tanpa diskon |
| `Kendaraan` | Abstract | Data sepeda, status ketersediaan, dan perhitungan biaya |
| `SepedaBiasa` | Class (turunan `Kendaraan`) | Sepeda dengan tarif Rp5.000 per jam |
| `SepedaListrik` | Class (turunan `Kendaraan`) | Sepeda dengan tarif Rp10.000 per jam |
| `SepedaFactory` | Factory | Membuat objek sepeda berdasarkan jenisnya |
| `Transaksi` | Class | Mencatat sewa, denda, total, dan pembayaran |
| `StasiunParkir` | Class | Menyimpan dan mencari daftar sepeda |
| `SistemPenyewaan` | Class | Mengatur alur pendaftaran, sewa, kembali, dan bayar |
| `Main` | Class | Menu interaktif dan program utama |
| `Notifikasi` | Interface | Kontrak pengiriman pengingat pengembalian |
| `Pembayaran` | Interface | Kontrak proses pembayaran |

---

## Cara Menjalankan

**Persyaratan:** JDK 8 atau lebih baru.

Masuk ke folder project, lalu jalankan:

```bash
javac *.java
java Main
```

Di Windows (Command Prompt atau PowerShell), perintah yang sama bisa dipakai di folder `D:\Praktikum JAVA\UAS` atau folder project lainnya.

### Contoh penggunaan

```
Pilih menu: 1
Nama pengguna: Budi
Pilih jenis (1/2): 1          → daftar Budi sebagai mahasiswa

Pilih menu: 3
Pilih nomor pengguna: 1
Kode sepeda yang ingin disewa: SB-01
Durasi sewa (jam): 2          → sewa SB-01 selama 2 jam

Pilih menu: 4
Pilih nomor transaksi: 1
Terlambat berapa jam? (0 jika tepat waktu): 1
                              → total: Rp10.000 - diskon Rp2.000 + denda Rp5.000 = Rp13.000

Pilih menu: 5
Pilih nomor transaksi: 1
Jumlah pembayaran: 13000      → status LUNAS
```

### Menu

| No | Fitur |
|---|---|
| 1 | Daftar pengguna baru |
| 2 | Lihat daftar sepeda dan statusnya |
| 3 | Sewa sepeda |
| 4 | Kembalikan sepeda |
| 5 | Bayar |
| 6 | Lihat riwayat transaksi |
| 7 | Kirim pengingat ke semua pengguna |
| 0 | Keluar |

---

## Struktur Folder

```
uas-sepeda/
├── Main.java
├── Pengguna.java
├── Mahasiswa.java
├── Umum.java
├── Kendaraan.java
├── SepedaBiasa.java
├── SepedaListrik.java
├── SepedaFactory.java
├── Transaksi.java
├── StasiunParkir.java
├── SistemPenyewaan.java
├── Notifikasi.java
├── Pembayaran.java
├── BikeKampus_UML_Class_Diagram_v2.png
├── BikeKampus_UML_Class_Diagram_v2.svg
├── BikeKampus_UML.mmd
├── DOKUMENTASI.md
├── output.txt
└── README.md
```

---

## Diagram UML

Diagram kelas di bawah ini ditampilkan langsung oleh GitHub dari kode Mermaid.

```mermaid
classDiagram
    direction TB

    class Main {
        +main(args String[]) void$
    }

    class SistemPenyewaan {
        -stasiun StasiunParkir
        -daftarPengguna List~Pengguna~
        -riwayat List~Transaksi~
        +daftarPengguna(p Pengguna) void
        +sewa(p Pengguna, kode String, durasi int) Transaksi
        +kembalikan(t Transaksi, jamTerlambat int) void
        +bayar(t Transaksi, jumlah double) boolean
        +kirimPengingatSemua() void
        +getRiwayat() List~Transaksi~
    }

    class StasiunParkir {
        -nama String
        -daftarKendaraan List~Kendaraan~
        +tambahKendaraan(k Kendaraan) void
        +cariKendaraan(kode String) Kendaraan
        +getSemuaKendaraan() List~Kendaraan~
        +tampilkanStatus() void
    }

    class Transaksi {
        -kode String
        -durasiJam int
        -jamTerlambat int
        -dibayar double
        -status String
        +selesaikan(jamTerlambat int) void
        +getBiayaSewa() double
        +getNominalDiskon() double
        +getDenda() double
        +getTotal() double
        +getSisa() double
        +bayar(jumlah double) boolean
    }

    class SepedaFactory {
        +buat(jenis String, kode String) Kendaraan$
    }

    class Pengguna {
        <<abstract>>
        -id String
        -nama String
        +getId() String
        +getNama() String
        +getJenis() String*
        +getDiskon() double*
    }

    class Mahasiswa {
        +getJenis() String
        +getDiskon() double
        +kirimPengingat() void
    }

    class Umum {
        +getJenis() String
        +getDiskon() double
        +kirimPengingat() void
    }

    class Kendaraan {
        <<abstract>>
        -kode String
        -tersedia boolean
        +getKode() String
        +isTersedia() boolean
        +setTersedia(t boolean) void
        +getJenis() String*
        +getTarifPerJam() double*
        +hitungBiaya(jam int) double
    }

    class SepedaBiasa {
        +getJenis() String
        +getTarifPerJam() double
    }

    class SepedaListrik {
        +getJenis() String
        +getTarifPerJam() double
    }

    class Notifikasi {
        <<interface>>
        +kirimPengingat() void*
    }

    class Pembayaran {
        <<interface>>
        +bayar(jumlah double) boolean*
    }

    %% Inheritance
    Pengguna <|-- Mahasiswa
    Pengguna <|-- Umum
    Kendaraan <|-- SepedaBiasa
    Kendaraan <|-- SepedaListrik

    %% Interface realization
    Notifikasi <|.. Mahasiswa
    Notifikasi <|.. Umum
    Pembayaran <|.. Transaksi

    %% Dependency
    Main ..> SistemPenyewaan
    Main ..> SepedaFactory
    SepedaFactory ..> Kendaraan : membuat

    %% Aggregation
    StasiunParkir "1" o-- "0..*" Kendaraan : berisi
    SistemPenyewaan "1" o-- "0..*" Pengguna : mendaftarkan

    %% Composition
    SistemPenyewaan "1" *-- "0..*" Transaksi : mengelola

    %% Association
    SistemPenyewaan "1" --> "1" StasiunParkir : menggunakan
    Transaksi "0..*" --> "1" Pengguna : milik
    Transaksi "0..*" --> "1" Kendaraan : sewa
```

Gambar versi PNG (untuk dicetak atau dibuka tanpa Mermaid):

![Diagram UML BikeKampus](BikeKampus_UML_Class_Diagram_v2.png)

File tersedia dalam tiga format: `BikeKampus_UML_Class_Diagram_v2.png`, `BikeKampus_UML_Class_Diagram_v2.svg`, dan `BikeKampus_UML.mmd`.

---

## Keterbatasan

- Data hanya disimpan di memori dan akan hilang saat program ditutup.
- Pembayaran dimasukkan secara manual lewat input, belum terhubung ke sistem pembayaran.
- Belum ada antarmuka grafis (GUI).

## Pengembangan Selanjutnya

- Menyimpan data ke database (misalnya MySQL atau SQLite).
- Menambahkan antarmuka grafis dengan JavaFX atau Swing.
- Menambahkan jenis sepeda dan tarif yang bisa diatur oleh admin.

---

## Video Demo

Penjelasan konsep dan demo program tersedia di YouTube:
**https://youtu.be/99XieM1Kz98**
