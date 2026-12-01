import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

// Kelas khusus untuk menyimpan dan memuat data dari file teks.
// Dipisah dari Main agar tugas tampilan (GUI) dan tugas file tidak tercampur.
public class PenyimpananData {

    // Lokasi file data (dibuat otomatis di folder tempat program dijalankan).
    private static final Path FOLDER = Paths.get("data");
    private static final Path FILE_TANAMAN = FOLDER.resolve("tanaman.txt");
    private static final Path FILE_PERAWATAN = FOLDER.resolve("perawatan.txt");

    // Pemisah antar kolom dalam satu baris file.
    private static final String PEMISAH = "\t";

    // Menyimpan semua data tanaman dan perawatan ke file.
    public static void simpan(List<Tanaman> daftarTanaman, List<Perawatan> daftarPerawatan)
            throws IOException {

        Files.createDirectories(FOLDER);

        List<String> barisTanaman = new ArrayList<>();
        for (Tanaman t : daftarTanaman) {
            barisTanaman.add(t.getJenis() + PEMISAH + bersihkan(t.getNama()));
        }

        List<String> barisPerawatan = new ArrayList<>();
        for (Perawatan p : daftarPerawatan) {
            barisPerawatan.add(p.getJenisPerawatan()
                    + PEMISAH + bersihkan(p.getNamaTanaman())
                    + PEMISAH + p.getTanggal()
                    + PEMISAH + bersihkan(p.getCatatan()));
        }

        Files.write(FILE_TANAMAN, barisTanaman, StandardCharsets.UTF_8);
        Files.write(FILE_PERAWATAN, barisPerawatan, StandardCharsets.UTF_8);
    }

    // Membaca data tanaman dari file. Jika file belum ada, hasilnya list kosong.
    public static ArrayList<Tanaman> muatTanaman() throws IOException {

        ArrayList<Tanaman> hasil = new ArrayList<>();

        if (!Files.exists(FILE_TANAMAN)) {
            return hasil;
        }

        for (String baris : Files.readAllLines(FILE_TANAMAN, StandardCharsets.UTF_8)) {
            String[] kolom = baris.split(PEMISAH, -1);

            // Lewati baris yang rusak.
            if (kolom.length < 2 || kolom[1].trim().isEmpty()) {
                continue;
            }

            if ("Tanaman Hias".equals(kolom[0])) {
                hasil.add(new TanamanHias(kolom[1]));
            } else {
                hasil.add(new TanamanBuah(kolom[1]));
            }
        }

        return hasil;
    }

    // Membaca data perawatan dari file. Jika file belum ada, hasilnya list kosong.
    public static ArrayList<Perawatan> muatPerawatan() throws IOException {

        ArrayList<Perawatan> hasil = new ArrayList<>();

        if (!Files.exists(FILE_PERAWATAN)) {
            return hasil;
        }

        for (String baris : Files.readAllLines(FILE_PERAWATAN, StandardCharsets.UTF_8)) {
            String[] kolom = baris.split(PEMISAH, -1);

            // Lewati baris yang rusak.
            if (kolom.length < 4) {
                continue;
            }

            String jenis = kolom[0];
            String nama = kolom[1];
            String tanggal = kolom[2];
            String catatan = kolom[3];

            // Polimorfisme: membuat objek sesuai jenis perawatan yang tersimpan.
            if ("Penyiraman".equals(jenis)) {
                hasil.add(new Penyiraman(nama, tanggal, catatan));
            } else if ("Pemupukan".equals(jenis)) {
                hasil.add(new Pemupukan(nama, tanggal, catatan));
            } else if ("Pemangkasan".equals(jenis)) {
                hasil.add(new Pemangkasan(nama, tanggal, catatan));
            } else if ("Penyiangan".equals(jenis)) {
                hasil.add(new Penyiangan(nama, tanggal, catatan));
            }
        }

        return hasil;
    }

    // Mengganti tab dan baris baru dengan spasi agar format file tidak rusak.
    private static String bersihkan(String teks) {
        return teks.replace("\t", " ").replace("\r", " ").replace("\n", " ");
    }
}
