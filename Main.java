import java.awt.*;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// Main mewarisi JFrame (inheritance), jadi class ini langsung menjadi jendela aplikasi.
public class Main extends JFrame {

    // ArrayList untuk menyimpan objek tanaman dan perawatan.
    private ArrayList<Tanaman> daftarTanaman = new ArrayList<>();
    private ArrayList<Perawatan> daftarPerawatan = new ArrayList<>();

    // Model tabel tanaman.
    private DefaultTableModel modelTanaman = new DefaultTableModel(
            new String[]{"Nama Tanaman", "Jenis", "Saran Perawatan"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    // Model tabel perawatan.
    private DefaultTableModel modelPerawatan = new DefaultTableModel(
            new String[]{"Jenis Perawatan", "Nama Tanaman", "Tanggal", "Catatan"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    // Model daftar nama tanaman untuk combobox di halaman perawatan.
    // Otomatis ikut berubah saat tanaman ditambah atau dihapus.
    private DefaultComboBoxModel<String> modelNamaTanaman = new DefaultComboBoxModel<>();

    // Constructor untuk mengatur jendela aplikasi.
    public Main() {
        setTitle("Sistem Perawatan Tanaman");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Memuat data yang tersimpan dari pemakaian sebelumnya.
        muatData();

        // Membuat dua tab halaman aplikasi.
        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Data Tanaman", buatPanelTanaman());
        tabs.addTab("Jadwal Perawatan", buatPanelPerawatan());

        add(tabs);
    }

    // Membaca data dari file lalu mengisi list, tabel, dan combobox.
    private void muatData() {
        try {
            for (Tanaman t : PenyimpananData.muatTanaman()) {
                daftarTanaman.add(t);
                modelNamaTanaman.addElement(t.getNama());
                modelTanaman.addRow(new Object[]{
                        t.getNama(),
                        t.getJenis(),
                        t.getSaranPerawatan()
                });
            }

            for (Perawatan p : PenyimpananData.muatPerawatan()) {
                daftarPerawatan.add(p);
                modelPerawatan.addRow(new Object[]{
                        p.getJenisPerawatan(),
                        p.getNamaTanaman(),
                        p.getTanggal(),
                        p.getCatatan()
                });
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this, "Gagal memuat data tersimpan: " + e.getMessage());
        }
    }

    // Menyimpan data ke file. Dipanggil setiap kali data berubah.
    private void simpanData() {
        try {
            PenyimpananData.simpan(daftarTanaman, daftarPerawatan);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this, "Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Halaman pertama: form dan tabel data tanaman.
    private JPanel buatPanelTanaman() {

        JPanel panel = new JPanel(new BorderLayout(10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JTextField inputNama = new JTextField(15);

        JComboBox<String> pilihanJenis = new JComboBox<>(
                new String[]{"Tanaman Hias", "Tanaman Buah"});

        JButton tombolTambah = new JButton("Tambah Tanaman");
        JButton tombolHapus = new JButton("Hapus Tanaman");

        form.add(new JLabel("Nama Tanaman:"));
        form.add(inputNama);
        form.add(new JLabel("Jenis:"));
        form.add(pilihanJenis);
        form.add(tombolTambah);
        form.add(tombolHapus);

        JTable tabel = new JTable(modelTanaman);
        tabel.setRowHeight(28);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabel), BorderLayout.CENTER);

        // Berjalan saat tombol Tambah Tanaman diklik.
        tombolTambah.addActionListener(e -> {

            String nama = inputNama.getText().trim();

            // Validasi nama tanaman.
            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Nama tanaman belum diisi.");
                inputNama.requestFocus();
                return;
            }

            // Validasi: nama tanaman tidak boleh sama (agar pilihan di combobox jelas).
            for (Tanaman t : daftarTanaman) {
                if (t.getNama().equalsIgnoreCase(nama)) {
                    JOptionPane.showMessageDialog(
                            this, "Tanaman dengan nama tersebut sudah ada.");
                    inputNama.requestFocus();
                    return;
                }
            }

            // Polimorfisme: Tanaman dapat berupa TanamanHias atau TanamanBuah.
            Tanaman tanaman;

            if ("Tanaman Hias".equals(pilihanJenis.getSelectedItem())) {
                tanaman = new TanamanHias(nama);
            } else {
                tanaman = new TanamanBuah(nama);
            }

            daftarTanaman.add(tanaman);
            modelNamaTanaman.addElement(tanaman.getNama());

            modelTanaman.addRow(new Object[]{
                    tanaman.getNama(),
                    tanaman.getJenis(),
                    tanaman.getSaranPerawatan()
            });

            simpanData();

            inputNama.setText("");
            inputNama.requestFocus();

            JOptionPane.showMessageDialog(
                    this, "Data tanaman berhasil ditambahkan.");
        });

        // Berjalan saat tombol Hapus Tanaman diklik.
        tombolHapus.addActionListener(e -> {

            int baris = tabel.getSelectedRow();

            if (baris == -1) {
                JOptionPane.showMessageDialog(
                        this, "Pilih tanaman yang ingin dihapus terlebih dahulu.");
                return;
            }

            String nama = daftarTanaman.get(baris).getNama();

            int konfirmasi = JOptionPane.showConfirmDialog(
                    this,
                    "Hapus tanaman \"" + nama + "\"?\n"
                            + "Jadwal perawatan tanaman ini juga akan ikut terhapus.",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION);

            if (konfirmasi != JOptionPane.YES_OPTION) {
                return;
            }

            // Hapus tanaman dari list, tabel, dan combobox.
            daftarTanaman.remove(baris);
            modelTanaman.removeRow(baris);
            modelNamaTanaman.removeElement(nama);

            // Hapus semua jadwal perawatan milik tanaman ini (dari belakang agar index aman).
            for (int i = daftarPerawatan.size() - 1; i >= 0; i--) {
                if (daftarPerawatan.get(i).getNamaTanaman().equalsIgnoreCase(nama)) {
                    daftarPerawatan.remove(i);
                    modelPerawatan.removeRow(i);
                }
            }

            simpanData();

            JOptionPane.showMessageDialog(
                    this, "Data tanaman berhasil dihapus.");
        });

        return panel;
    }

    // Halaman kedua: form dan tabel jadwal perawatan.
    private JPanel buatPanelPerawatan() {

        JPanel panel = new JPanel(new BorderLayout(10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Form dengan 4 baris dan 2 kolom.
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));

        // Nama tanaman dipilih dari daftar tanaman yang sudah ditambahkan.
        JComboBox<String> pilihanNama = new JComboBox<>(modelNamaTanaman);
        JTextField inputTanggal = new JTextField();
        JTextField inputCatatan = new JTextField();

        JComboBox<String> pilihanPerawatan = new JComboBox<>(
                new String[]{"Penyiraman", "Pemupukan", "Pemangkasan", "Penyiangan"});

        form.add(new JLabel("Nama Tanaman:"));
        form.add(pilihanNama);

        form.add(new JLabel("Jenis Perawatan:"));
        form.add(pilihanPerawatan);

        form.add(new JLabel("Tanggal (dd-mm-yyyy):"));
        form.add(inputTanggal);

        form.add(new JLabel("Catatan:"));
        form.add(inputCatatan);

        JButton tombolSimpan = new JButton("Simpan Jadwal");
        JButton tombolHapusJadwal = new JButton("Hapus Jadwal");

        // Panel tombol.
        JPanel bagianTombol = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        bagianTombol.add(tombolHapusJadwal);
        bagianTombol.add(tombolSimpan);

        // Panel gabungan form dan tombol.
        JPanel bagianAtas = new JPanel(
                new BorderLayout(5, 10));

        bagianAtas.add(form, BorderLayout.CENTER);
        bagianAtas.add(bagianTombol, BorderLayout.SOUTH);

        JTable tabel = new JTable(modelPerawatan);
        tabel.setRowHeight(28);

        panel.add(bagianAtas, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabel), BorderLayout.CENTER);

        // Berjalan saat tombol Simpan Jadwal diklik.
        tombolSimpan.addActionListener(e -> {

            // Validasi: harus ada tanaman terdaftar terlebih dahulu.
            if (pilihanNama.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(
                        this, "Belum ada tanaman. Tambahkan tanaman di tab Data Tanaman dulu.");
                return;
            }

            String nama = (String) pilihanNama.getSelectedItem();
            String tanggal = inputTanggal.getText().trim();
            String catatan = inputCatatan.getText().trim();

            // Validasi tanggal.
            if (tanggal.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Tanggal harus diisi.");
                inputTanggal.requestFocus();
                return;
            }

            // Validasi format tanggal dd-mm-yyyy.
            SimpleDateFormat formatTanggal =
                    new SimpleDateFormat("dd-MM-yyyy");

            formatTanggal.setLenient(false);

            try {
                Date tanggalValid = formatTanggal.parse(tanggal);

                if (!formatTanggal.format(tanggalValid).equals(tanggal)) {
                    throw new ParseException(
                            "Format tanggal tidak sesuai", 0);
                }

            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Format tanggal salah. Gunakan dd-mm-yyyy, contoh 25-11-2026.");
                inputTanggal.requestFocus();
                return;
            }

            // Polimorfisme: Perawatan dapat berupa Penyiraman, Pemupukan,
            // Pemangkasan, atau Penyiangan.
            Perawatan perawatan;
            String jenis = (String) pilihanPerawatan.getSelectedItem();

            if ("Penyiraman".equals(jenis)) {
                perawatan = new Penyiraman(nama, tanggal, catatan);
            } else if ("Pemupukan".equals(jenis)) {
                perawatan = new Pemupukan(nama, tanggal, catatan);
            } else if ("Pemangkasan".equals(jenis)) {
                perawatan = new Pemangkasan(nama, tanggal, catatan);
            } else {
                perawatan = new Penyiangan(nama, tanggal, catatan);
            }

            daftarPerawatan.add(perawatan);

            // Memasukkan data ke tabel.
            modelPerawatan.addRow(new Object[]{
                    perawatan.getJenisPerawatan(),
                    perawatan.getNamaTanaman(),
                    perawatan.getTanggal(),
                    perawatan.getCatatan()
            });

            simpanData();

            // Mengosongkan form.
            inputTanggal.setText("");
            inputCatatan.setText("");

            inputTanggal.requestFocus();

            JOptionPane.showMessageDialog(
                    this, "Jadwal berhasil disimpan.");
        });

        // Berjalan saat tombol Hapus Jadwal diklik.
        tombolHapusJadwal.addActionListener(e -> {

            int baris = tabel.getSelectedRow();

            if (baris == -1) {
                JOptionPane.showMessageDialog(
                        this, "Pilih jadwal yang ingin dihapus terlebih dahulu.");
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                    this,
                    "Hapus jadwal yang dipilih?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION);

            if (konfirmasi != JOptionPane.YES_OPTION) {
                return;
            }

            daftarPerawatan.remove(baris);
            modelPerawatan.removeRow(baris);

            simpanData();

            JOptionPane.showMessageDialog(
                    this, "Jadwal berhasil dihapus.");
        });

        return panel;
    }

    // Main: titik awal program.
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}
