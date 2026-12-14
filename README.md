<div align="center">

# 🚲 BikeKampus

### Sistem Penyewaan Sepeda Kampus

Project UAS Praktikum Pemrograman Berbasis Objek · Java

[![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white)](https://www.java.com)
[![OOP](https://img.shields.io/badge/Paradigma-OOP-blue)](#-konsep-oop)
[![Video](https://img.shields.io/badge/Video-YouTube-red?logo=youtube&logoColor=white)](https://youtu.be/99XieM1Kz98)

</div>

---

## 👤 Identitas

| | |
|---|---|
| **Nama** | Febrian Catur Wahyu Fibisono |
| **NRP** | 3125600035 |
| **Kelas** | 2 S.Tr. Teknik Informatika B |
| **Video demo** | [youtu.be/99XieM1Kz98](https://youtu.be/99XieM1Kz98) |

---

## 📖 Deskripsi

BikeKampus mensimulasikan penyewaan sepeda di lingkungan kampus. Pengguna dapat mendaftar sebagai **mahasiswa** atau **umum**, menyewa sepeda, mengembalikannya, lalu membayar tagihan, termasuk secara bertahap.

| Aturan | Nilai |
|---|---|
| Sepeda biasa | Rp5.000 / jam |
| Sepeda listrik | Rp10.000 / jam |
| Diskon mahasiswa | 20% |
| Denda keterlambatan | Rp5.000 / jam |

**Alur bisnis:** pendaftaran pengguna → penyewaan sepeda → pengembalian dan pembayaran.

---

## 🧩 Diagram UML

![Diagram UML BikeKampus](BikeKampus_UML_Class_Diagram_v2.png)

---

## 🧠 Konsep OOP

| Konsep | Penerapan |
|---|---|
| **Encapsulation** | Atribut `private`, diakses lewat getter dan setter |
| **Inheritance** | `Pengguna` → `Mahasiswa`, `Umum`; `Kendaraan` → `SepedaBiasa`, `SepedaListrik` |
| **Abstract class** | `Pengguna`, `Kendaraan` |
| **Interface** | `Notifikasi`, `Pembayaran` |
| **Polymorphism** | `hitungBiaya()` menghasilkan nilai berbeda sesuai jenis sepeda |
| **Aggregation** | `StasiunParkir` berisi banyak `Kendaraan` |
| **Composition** | `SistemPenyewaan` mengelola banyak `Transaksi` |
| **Association** | `Transaksi` terhubung dengan `Pengguna` dan `Kendaraan` |
| **Design pattern** | Factory Method pada `SepedaFactory` |

---

## 🚀 Cara Menjalankan

**Persyaratan:** JDK 8 atau lebih baru.

```bash
javac *.java
java Main
```

### Contoh alur

```text
1 → daftar pengguna       : Budi, mahasiswa
3 → sewa sepeda           : Budi, SB-01, 2 jam
4 → kembalikan sepeda     : terlambat 1 jam  → total Rp13.000
5 → bayar                 : Rp13.000         → LUNAS
```

### Menu

| No | Fitur |
|:---:|---|
| 1 | Daftar pengguna baru |
| 2 | Lihat daftar sepeda |
| 3 | Sewa sepeda |
| 4 | Kembalikan sepeda |
| 5 | Bayar |
| 6 | Riwayat transaksi |
| 7 | Kirim pengingat |
| 0 | Keluar |

---

## 📁 Struktur Folder

```text
uas-sepeda/
├── Main.java               # Program utama dan menu
├── Pengguna.java           # Abstract class
├── Mahasiswa.java
├── Umum.java
├── Kendaraan.java          # Abstract class
├── SepedaBiasa.java
├── SepedaListrik.java
├── SepedaFactory.java      # Factory Method
├── Transaksi.java
├── StasiunParkir.java
├── SistemPenyewaan.java
├── Notifikasi.java         # Interface
├── Pembayaran.java         # Interface
├── BikeKampus_UML_Class_Diagram_v2.png
└── README.md
```

---

## ⚠️ Keterbatasan

- Data disimpan di memori dan hilang saat program ditutup.
- Belum ada antarmuka grafis (GUI).
- Pembayaran masih berupa input manual.

## 🔮 Pengembangan

- Penyimpanan data ke database (MySQL atau SQLite).
- Antarmuka grafis dengan JavaFX atau Swing.
- Pengaturan tarif dan jenis sepeda oleh admin.

---

<div align="center">

**Febrian Catur Wahyu Fibisono · 3125600035**

</div>
