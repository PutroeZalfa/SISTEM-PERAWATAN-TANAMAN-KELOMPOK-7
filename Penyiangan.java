// Kelas turunan dari Perawatan khusus untuk aktivitas penyiangan (membersihkan gulma).
public class Penyiangan extends Perawatan {

    public Penyiangan(String namaTanaman, String tanggal, String catatan) {
        super(namaTanaman, tanggal, catatan);
    }

    // Menentukan jenis aktivitas sebagai penyiangan.
    @Override
    public String getJenisPerawatan() {
        return "Penyiangan";
    }
}
