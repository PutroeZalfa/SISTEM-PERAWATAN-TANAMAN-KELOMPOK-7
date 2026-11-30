# 🌱 Sistem Perawatan Tanaman — Kelompok 7

Aplikasi desktop **Java Swing** untuk mencatat data tanaman dan jadwal perawatannya (penyiraman & pemupukan), dengan konsep **OOP**. Tugas UAS Pemrograman Berorientasi Objek, Informatika USK.

![Data Tanaman](screenshots/data-tanaman.png)
![Jadwal Perawatan](screenshots/jadwal-perawatan.png)

## Fitur

- **Data Tanaman**: tambah tanaman (Hias/Buah) dan tampilkan saran perawatan otomatis.
- **Jadwal Perawatan**: catat penyiraman/pemupukan lengkap dengan tanggal (`dd-mm-yyyy`) dan catatan.
- Validasi input kosong dan format tanggal.

## Konsep OOP

- **Abstraksi**: `Tanaman` dan `Perawatan` adalah abstract class.
- **Enkapsulasi**: atribut `private` dengan getter/setter.
- **Pewarisan**: `TanamanHias`, `TanamanBuah` → `Tanaman`; `Penyiraman`, `Pemupukan` → `Perawatan`; `Main` → `JFrame`.
- **Polimorfisme**: override `getSaranPerawatan()`, `getJenisPerawatan()`, dan `toString()`.

## Struktur

```
├── Main.java        # Jendela utama & logika tombol
├── Tanaman.java     # Abstract class
├── TanamanHias.java
├── TanamanBuah.java
├── Perawatan.java   # Abstract class
├── Penyiraman.java
└── Pemupukan.java
```

## Cara Menjalankan

Butuh **JDK 8+**.

```bash
git clone https://github.com/<username-github>/SISTEM-PERAWATAN-TANAMAN-KELOMPOK-7.git
cd SISTEM-PERAWATAN-TANAMAN-KELOMPOK-7
javac *.java
java Main
```

## Cara Pakai

1. Tab **Data Tanaman**: isi nama, pilih jenis, klik **Tambah Tanaman**.
2. Tab **Jadwal Perawatan**: isi nama, pilih jenis perawatan, isi tanggal (contoh `25-11-2026`), klik **Simpan Jadwal**.

## Batasan

Data hanya disimpan di memori (hilang saat aplikasi ditutup) dan belum ada fitur edit/hapus.

## Tim

| Nama | NIM |
|---|---|
| Mirdha Aulia Zahra | 2408107010115 |
| Putroe Zalfa | 250810701100024 |

Dosen Pengampu: Maulyanda, S.Tr.Kom., M.Kom
