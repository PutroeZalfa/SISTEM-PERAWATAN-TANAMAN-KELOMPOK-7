# 🌱 Sistem Perawatan Tanaman

Aplikasi desktop berbasis **Java Swing** untuk mencatat data tanaman beserta saran perawatannya, dan menyimpan jadwal perawatan (penyiraman, pemupukan, pemangkasan, dan penyiangan). Dibuat dengan menerapkan konsep **Object-Oriented Programming (OOP)**.

🎓 Project ini disusun untuk memenuhi tugas Ujian Akhir Semester (UAS) mata kuliah **Pemrograman Berorientasi Objek**, Jurusan Informatika, FMIPA, Universitas Syiah Kuala.

## 📖 Latar Belakang

Pemilik tanaman sering lupa menyiram dan memupuk tepat waktu. Kebutuhan tiap jenis tanaman juga berbeda: tanaman hias perlu memperhatikan kelembapan tanah, sedangkan tanaman buah perlu memperhatikan kebutuhan air dan pemupukan. Jika dicatat manual, data tanaman dan jadwal perawatan menjadi kurang tertata. Aplikasi ini dibuat untuk membantu pencatatan tersebut.

## ✨ Fitur

**🪴 Tab Data Tanaman**
- ➕ Menambah tanaman dengan nama dan jenis (Tanaman Hias / Tanaman Buah).
- 💡 Saran perawatan terisi otomatis sesuai jenis tanaman.
- 📋 Daftar tanaman ditampilkan dalam tabel.
- 🗑️ Menghapus tanaman yang dipilih (dengan konfirmasi). Jadwal perawatan milik tanaman tersebut ikut terhapus.

**📅 Tab Jadwal Perawatan**
- 🔽 Nama tanaman dipilih lewat combo box yang berisi tanaman dari tab Data Tanaman.
- 💧 Menyimpan jadwal Penyiraman, Pemupukan, Pemangkasan, atau Penyiangan beserta tanggal (`dd-mm-yyyy`) dan catatan.
- 📋 Daftar jadwal ditampilkan dalam tabel.
- 🗑️ Menghapus jadwal yang dipilih (dengan konfirmasi).

**💾 Penyimpanan Data**
- Data tanaman dan jadwal tersimpan otomatis ke folder `data/` (`tanaman.txt` dan `perawatan.txt`) setiap kali ada perubahan, dan dimuat kembali saat aplikasi dibuka.

**⚠️ Validasi Input**
- Nama tanaman kosong: dialog "Nama tanaman belum diisi."
- Nama tanaman sudah ada (huruf besar/kecil dianggap sama): dialog "Tanaman dengan nama tersebut sudah ada."
- Belum ada tanaman saat menyimpan jadwal: dialog "Belum ada tanaman. Tambahkan tanaman di tab Data Tanaman dulu."
- Tanggal jadwal kosong: dialog "Tanggal harus diisi."
- Format tanggal salah (misalnya `5-1-2026`) atau tanggal tidak ada di kalender (misalnya `31-02-2026`): dialog "Format tanggal salah. Gunakan dd-mm-yyyy, contoh 25-11-2026."
- Menghapus tanpa memilih baris: dialog "Pilih tanaman/jadwal yang ingin dihapus terlebih dahulu."

## 🧩 Konsep OOP yang Diterapkan

| Konsep | Penerapan |
| --- | --- |
| 🔒 **Enkapsulasi** | Atribut dibuat `private` (`nama`, `jenis` pada `Tanaman`; `namaTanaman`, `tanggal`, `catatan` pada `Perawatan`) dan diakses lewat getter/setter. |
| 🧬 **Pewarisan** | `TanamanHias` dan `TanamanBuah` mewarisi `Tanaman`; `Penyiraman`, `Pemupukan`, `Pemangkasan`, dan `Penyiangan` mewarisi `Perawatan`; `Main` mewarisi `JFrame`. |
| 🎭 **Polimorfisme** | `getSaranPerawatan()` dan `getJenisPerawatan()` di-override di tiap kelas turunan. Di `Main`, objek disimpan sebagai tipe induk lalu dibuat sesuai pilihan pengguna. |
| 🎨 **Abstraksi** | `Tanaman` dan `Perawatan` adalah abstract class dengan metode abstrak yang wajib diisi kelas turunan. |

## 🏗️ Struktur Kelas

```
Tanaman (abstract)
├── TanamanHias
└── TanamanBuah

Perawatan (abstract)
├── Penyiraman
├── Pemupukan
├── Pemangkasan
└── Penyiangan

PenyimpananData (simpan dan muat file)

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
| `Pemangkasan.java` | Turunan `Perawatan` untuk pemangkasan. |
| `Penyiangan.java` | Turunan `Perawatan` untuk penyiangan (membersihkan gulma). |
| `PenyimpananData.java` | Menyimpan dan memuat data tanaman dan perawatan dari file teks di folder `data/`. |
| `Main.java` | Jendela utama (GUI), penyimpanan data di `ArrayList`, dan validasi input. |

## 🛠️ Teknologi

- ☕ Java (JDK 8 atau lebih baru)
- 🖼️ Java Swing: `JFrame`, `JTabbedPane`, `JPanel`, `JTable`, `JTextField`, `JComboBox`, `JButton`, `JOptionPane`
- 📆 `SimpleDateFormat` untuk validasi tanggal
- 💾 Data aktif disimpan di `ArrayList` dan `DefaultTableModel`, lalu disimpan permanen ke file teks memakai `java.nio.file` (`Files`)
- 📈 Metode pengembangan: Waterfall
- 🐙 Git dan GitHub untuk penyimpanan kode

## 🚀 Cara Menjalankan

**Prasyarat:** JDK sudah terpasang. Cek dengan `java -version` dan `javac -version`.

1. Unduh atau clone repository ini, lalu pastikan semua berkas `.java` berada dalam satu folder.
2. Buka terminal di folder tersebut.
3. Kompilasi dan jalankan:

```bash
javac *.java
java Main
```

Atau buka folder di IDE Java (NetBeans, VS Code, IntelliJ IDEA) lalu jalankan `Main.java`.

## 📝 Cara Penggunaan

**➕ Menambah tanaman**
1. Buka tab **Data Tanaman**.
2. Ketik nama di kolom **Nama Tanaman**.
3. Pilih **Jenis**: Tanaman Hias atau Tanaman Buah.
4. Klik **Tambah Tanaman**. Tanaman muncul di tabel beserta saran perawatannya.

**🗑️ Menghapus tanaman**
1. Di tab **Data Tanaman**, klik baris tanaman yang ingin dihapus.
2. Klik **Hapus Tanaman**, lalu konfirmasi. Jadwal milik tanaman itu ikut terhapus.

**📅 Mencatat jadwal perawatan**
1. Buka tab **Jadwal Perawatan**.
2. Pilih **Nama Tanaman** dari combo box (tambahkan tanaman dulu di tab Data Tanaman jika kosong).
3. Pilih **Jenis Perawatan**: Penyiraman, Pemupukan, Pemangkasan, atau Penyiangan.
4. Isi **Tanggal** dengan format `dd-mm-yyyy`, contoh `25-11-2026`.
5. Isi **Catatan** (opsional).
6. Klik **Simpan Jadwal**. Jadwal muncul di tabel.

**🗑️ Menghapus jadwal**
1. Di tab **Jadwal Perawatan**, klik baris jadwal yang ingin dihapus.
2. Klik **Hapus Jadwal**, lalu konfirmasi.

💾 Data tersimpan otomatis di folder `data/` dan muncul kembali saat aplikasi dibuka.

## 🧪 Pengujian

Pengujian dilakukan dengan metode black-box pada 7 skenario: tambah tanaman hias, tambah tanaman buah, nama tanaman kosong, simpan penyiraman, simpan pemupukan, kolom wajib kosong, dan format tanggal salah. Seluruh skenario berstatus **Sesuai** ✅.

## 🚧 Keterbatasan

- 📁 Data disimpan di file teks pada folder `data/` di lokasi program dijalankan, jadi tidak dibagikan antar komputer.
- ✏️ Belum ada fitur ubah (edit) data; data yang salah harus dihapus lalu diinput ulang.
- 📆 Validasi tanggal hanya memeriksa format dan keberadaan tanggal di kalender, belum memeriksa apakah tanggal sudah lewat.

## 🔮 Rencana Pengembangan

- ✏️ Fitur ubah (edit) data tanaman maupun jadwal.
- 🔍 Pencarian tanaman dan status jadwal.
- 🗄️ Penyimpanan ke basis data.

## 👥 Tim Pengembang (Kelompok 7)

| Nama | NIM |
| --- | --- |
| Mirdha Aulia Zahra | 2408107010115 |
| Putroe Zalfa | 250810701100024 |

👩‍🏫 **Dosen Pengampu:** Maulyanda, S.Tr.Kom., M.Kom
📚 **Mata Kuliah:** Pemrograman Berorientasi Objek
🏫 **Jurusan Informatika, FMIPA, Universitas Syiah Kuala, Banda Aceh, 2026**
