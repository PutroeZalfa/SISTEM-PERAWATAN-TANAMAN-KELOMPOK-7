# Sistem Perawatan Tanaman

Aplikasi desktop berbasis **Java Swing** untuk mencatat data tanaman beserta saran perawatannya, dan menyimpan jadwal penyiraman dan pemupukan. Dibuat dengan menerapkan konsep **Object-Oriented Programming (OOP)**.

Project ini disusun untuk memenuhi tugas Ujian Akhir Semester (UAS) mata kuliah **Pemrograman Berorientasi Objek**, Jurusan Informatika, FMIPA, Universitas Syiah Kuala.

## Latar Belakang

Pemilik tanaman sering lupa menyiram dan memupuk tepat waktu. Kebutuhan tiap jenis tanaman juga berbeda: tanaman hias perlu memperhatikan kelembapan tanah, sedangkan tanaman buah perlu memperhatikan kebutuhan air dan pemupukan. Jika dicatat manual, data tanaman dan jadwal perawatan menjadi kurang tertata. Aplikasi ini dibuat untuk membantu pencatatan tersebut.

## Fitur

**Tab Data Tanaman**
- Menambah tanaman dengan nama dan jenis (Tanaman Hias / Tanaman Buah).
- Saran perawatan terisi otomatis sesuai jenis tanaman.
- Daftar tanaman ditampilkan dalam tabel.

**Tab Jadwal Perawatan**
- Menyimpan jadwal Penyiraman atau Pemupukan beserta nama tanaman, tanggal (`dd-mm-yyyy`), dan catatan.
- Daftar jadwal ditampilkan dalam tabel.

**Validasi input**
- Nama tanaman kosong: dialog "Nama tanaman belum diisi."
- Nama atau tanggal jadwal kosong: dialog "Nama tanaman dan tanggal harus diisi."
- Format tanggal salah (misalnya `5-1-2026`) atau tanggal tidak ada di kalender (misalnya `31-02-2026`): dialog "Format tanggal salah. Gunakan dd-mm-yyyy, contoh 25-11-2026."

## Konsep OOP yang Diterapkan

| Konsep | Penerapan |
| --- | --- |
| **Enkapsulasi** | Atribut dibuat `private` (`nama`, `jenis` pada `Tanaman`; `namaTanaman`, `tanggal`, `catatan` pada `Perawatan`) dan diakses lewat getter/setter. |
| **Pewarisan** | `TanamanHias` dan `TanamanBuah` mewarisi `Tanaman`; `Penyiraman` dan `Pemupukan` mewarisi `Perawatan`; `Main` mewarisi `JFrame`. |
| **Polimorfisme** | `getSaranPerawatan()` dan `getJenisPerawatan()` di-override di tiap kelas turunan. Di `Main`, objek disimpan sebagai tipe induk lalu dibuat sesuai pilihan pengguna. |
| **Abstraksi** | `Tanaman` dan `Perawatan` adalah abstract class dengan metode abstrak yang wajib diisi kelas turunan. |

## Struktur Kelas

```
Tanaman (abstract)
├── TanamanHias
└── TanamanBuah

Perawatan (abstract)
├── Penyiraman
└── Pemupukan

Main (extends JFrame)
```

| Berkas | Keterangan |
| --- | --- |
| `Tanaman.java` | Abstract class tanaman: atribut `nama`, `jenis`, metode abstrak `getSaranPerawatan()`. |
| `TanamanHias.java` | Turunan `Tanaman` untuk tanaman hias. |
| `TanamanBuah.java` | Turunan `Tanaman` untuk tanaman buah. |
| `Perawatan.java` | Abstract class perawatan: atribut `namaTanaman`, `tanggal`, `catatan`, metode abstrak `getJenisPerawatan()`. |
| `Penyiraman.java` | Turunan `Perawatan` untuk penyiraman. |
| `Pemupukan.java` | Turunan `Perawatan` untuk pemupukan. |
| `Main.java` | Jendela utama (GUI), penyimpanan data di `ArrayList`, dan validasi input. |

## Teknologi

- Java (JDK 8 atau lebih baru)
- Java Swing: `JFrame`, `JTabbedPane`, `JPanel`, `JTable`, `JTextField`, `JComboBox`, `JButton`, `JOptionPane`
- `SimpleDateFormat` untuk validasi tanggal
- Data disimpan di `ArrayList` dan `DefaultTableModel` (di memori)
- Metode pengembangan: Waterfall
- Git dan GitHub untuk penyimpanan kode

## Cara Menjalankan

**Prasyarat:** JDK sudah terpasang. Cek dengan `java -version` dan `javac -version`.

1. Unduh atau clone repository ini, lalu pastikan semua berkas `.java` berada dalam satu folder.
2. Buka terminal di folder tersebut.
3. Kompilasi dan jalankan:

```bash
javac *.java
java Main
```

Atau buka folder di IDE Java (NetBeans, VS Code, IntelliJ IDEA) lalu jalankan `Main.java`.

## Cara Penggunaan

**Menambah tanaman**
1. Buka tab **Data Tanaman**.
2. Ketik nama di kolom **Nama Tanaman**.
3. Pilih **Jenis**: Tanaman Hias atau Tanaman Buah.
4. Klik **Tambah Tanaman**. Tanaman muncul di tabel beserta saran perawatannya.

**Mencatat jadwal perawatan**
1. Buka tab **Jadwal Perawatan**.
2. Isi **Nama Tanaman**.
3. Pilih **Jenis Perawatan**: Penyiraman atau Pemupukan.
4. Isi **Tanggal** dengan format `dd-mm-yyyy`, contoh `25-11-2026`.
5. Isi **Catatan** (opsional).
6. Klik **Simpan Jadwal**. Jadwal muncul di tabel.

## Pengujian

Pengujian dilakukan dengan metode black-box pada 7 skenario: tambah tanaman hias, tambah tanaman buah, nama tanaman kosong, simpan penyiraman, simpan pemupukan, kolom wajib kosong, dan format tanggal salah. Seluruh skenario berstatus **Sesuai**.

## Keterbatasan

- Data hanya disimpan di memori, sehingga **hilang saat aplikasi ditutup**.
- Belum ada fitur ubah dan hapus data.
- Nama tanaman pada jadwal diketik manual dan belum terhubung dengan tab Data Tanaman.
- Validasi tanggal hanya memeriksa format dan keberadaan tanggal di kalender, belum memeriksa apakah tanggal sudah lewat.

## Rencana Pengembangan

- Fitur ubah dan hapus data tanaman maupun jadwal.
- Penyimpanan permanen ke berkas CSV atau basis data.
- Menghubungkan nama tanaman pada jadwal dengan data di tab Data Tanaman (misalnya lewat combo box) dan menambahkan status jadwal.

## Tim Pengembang (Kelompok 7)

| Nama | NIM |
| --- | --- |
| Mirdha Aulia Zahra | 2408107010115 |
| Putroe Zalfa | 250810701100024 |

**Dosen Pengampu:** Maulyanda, S.Tr.Kom., M.Kom
**Mata Kuliah:** Pemrograman Berorientasi Objek
**Jurusan Informatika, FMIPA, Universitas Syiah Kuala, Banda Aceh, 2026**
