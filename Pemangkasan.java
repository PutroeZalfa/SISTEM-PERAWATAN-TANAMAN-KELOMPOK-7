// Kelas turunan dari Perawatan khusus untuk aktivitas pemangkasan tanaman.
public class Pemangkasan extends Perawatan {

    public Pemangkasan(String namaTanaman, String tanggal, String catatan) {
        super(namaTanaman, tanggal, catatan);
    }

    // Menentukan jenis aktivitas sebagai pemangkasan.
    @Override
    public String getJenisPerawatan() {
        return "Pemangkasan";
    }
}
