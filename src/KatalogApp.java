import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class KatalogApp extends JFrame {

    // Modul: Variabel & Tipe Data
    private ArrayList<Motor> daftarMotor = new ArrayList<>();
    // UPDATE: Queue sekarang menyimpan Object Pesanan, bukan String biasa
    private Queue<Pesanan> antreanPesanan = new LinkedList<>();

    // Komponen GUI
    private JComboBox<String> comboMotor;
    private JTextArea areaDetail;
    private JTextArea areaAntrean;
    private JTextField inputNama;
    private JButton tombolProses; // Tombol baru untuk Admin

    public KatalogApp() {
        // Setup Tampilan Dasar
        setTitle("Sistem Kasir & Pemesanan Motor (Full Version)");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // 1. ISI DATA MOTOR
        isiDataMotor();

        // --- PANEL ATAS ---
        JPanel panelAtas = new JPanel();
        panelAtas.setBackground(new Color(230, 240, 255));
        panelAtas.add(new JLabel("Pilih Motor: "));

        String[] namaNamaMotor = new String[daftarMotor.size()];
        for (int i = 0; i < daftarMotor.size(); i++) {
            namaNamaMotor[i] = daftarMotor.get(i).nama;
        }
        comboMotor = new JComboBox<>(namaNamaMotor);
        comboMotor.addActionListener(e -> tampilkanDetail());
        panelAtas.add(comboMotor);
        add(panelAtas, BorderLayout.NORTH);

        // --- PANEL TENGAH ---
        JPanel panelTengah = new JPanel(new GridLayout(1, 2, 10, 10));

        areaDetail = new JTextArea();
        areaDetail.setEditable(false);
        areaDetail.setFont(new Font("Monospaced", Font.BOLD, 14));
        areaDetail.setBorder(BorderFactory.createTitledBorder("Spesifikasi & Harga"));

        areaAntrean = new JTextArea();
        areaAntrean.setEditable(false);
        areaAntrean.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaAntrean.setBorder(BorderFactory.createTitledBorder("Antrean Kasir (Queue)"));

        panelTengah.add(new JScrollPane(areaDetail));
        panelTengah.add(new JScrollPane(areaAntrean));
        add(panelTengah, BorderLayout.CENTER);

        // --- PANEL BAWAH (Form & Tombol) ---
        JPanel panelBawah = new JPanel(new GridLayout(2, 1)); // Jadi 2 baris

        // Baris 1: Input User
        JPanel panelInput = new JPanel(new FlowLayout());
        panelInput.add(new JLabel("Nama Pembeli:"));
        inputNama = new JTextField(15);
        panelInput.add(inputNama);

        JButton tombolPesan = new JButton("Ambil Antrean");
        tombolPesan.setBackground(Color.CYAN);
        tombolPesan.addActionListener(e -> tambahKeAntrean());
        panelInput.add(tombolPesan);

        // Baris 2: Admin Action (BARU)
        JPanel panelAdmin = new JPanel(new FlowLayout());
        panelAdmin.setBackground(Color.LIGHT_GRAY);
        panelAdmin.add(new JLabel("[Area Kasir] "));

        tombolProses = new JButton("Proses Pembayaran (Next Queue)");
        tombolProses.setBackground(Color.ORANGE);
        tombolProses.addActionListener(e -> prosesPembayaran()); // Masuk ke logika bayar
        panelAdmin.add(tombolProses);

        panelBawah.add(panelInput);
        panelBawah.add(panelAdmin);
        add(panelBawah, BorderLayout.SOUTH);

        tampilkanDetail();
    }

    private void isiDataMotor() {
        daftarMotor.add(new MotorMatic("Honda Beat", 18000000, "110cc", "Luas"));
        daftarMotor.add(new MotorMatic("Yamaha Nmax", 32000000, "155cc", "Sangat Luas"));
        daftarMotor.add(new MotorSport("Kawasaki Ninja", 65000000, "250cc", "Full Fairing"));
        daftarMotor.add(new MotorSport("Honda CBR", 36000000, "150cc", "Sport Fairing"));
    }

    private void tampilkanDetail() {
        int index = comboMotor.getSelectedIndex();
        if (index >= 0) {
            Motor motor = daftarMotor.get(index);
            areaDetail.setText(motor.getInfo());
            double cicilan = motor.harga / 12;
            areaDetail.append("\n\nSimulasi Cicilan (12x): \nRp" + (int)cicilan + "/bulan");
        }
    }

    // LOGIKA 1: Tambah ke Queue
    private void tambahKeAntrean() {
        String nama = inputNama.getText();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama harus diisi!");
            return;
        }

        int index = comboMotor.getSelectedIndex();
        Motor motorDipilih = daftarMotor.get(index);

        // Buat Objek Pesanan Baru
        Pesanan pesananBaru = new Pesanan(nama, motorDipilih);

        // Masuk Queue (Enqueue)
        antreanPesanan.add(pesananBaru);

        updateTampilanAntrean();
        inputNama.setText("");
    }

    // LOGIKA 2: Bayar & Hapus dari Queue (Fitur Kasir)
    private void prosesPembayaran() {
        // Cek apakah antrean kosong?
        if (antreanPesanan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Antrean Kosong! Belum ada pembeli.");
            return;
        }

        // Ambil orang paling depan (tanpa hapus dulu) -> peek()
        Pesanan pembeliProses = antreanPesanan.peek();
        int totalHarga = pembeliProses.motorDibeli.harga;

        // Munculkan Dialog Input Uang
        String inputUang = JOptionPane.showInputDialog(this,
                "Processing: " + pembeliProses.namaPembeli +
                        "\nMotor: " + pembeliProses.motorDibeli.nama +
                        "\nTotal Tagihan: Rp" + totalHarga +
                        "\n\nMasukkan Uang Pembayaran (Rp):");

        if (inputUang != null && !inputUang.isEmpty()) {
            try {
                int uangBayar = Integer.parseInt(inputUang);

                // Cek Uang Kurang/Cukup
                if (uangBayar < totalHarga) {
                    JOptionPane.showMessageDialog(this, "Uang Kurang! Transaksi Dibatalkan.");
                } else {
                    // Transaksi Sukses
                    int kembalian = uangBayar - totalHarga;

                    // Hapus dari Queue (Dequeue) -> poll()
                    antreanPesanan.poll();
                    updateTampilanAntrean();

                    // Cetak Struk
                    JOptionPane.showMessageDialog(this,
                            "=== STRUK PEMBELIAN ===\n" +
                                    "Pembeli: " + pembeliProses.namaPembeli + "\n" +
                                    "Unit: " + pembeliProses.motorDibeli.nama + "\n" +
                                    "Bayar: Rp" + uangBayar + "\n" +
                                    "Kembalian: Rp" + kembalian + "\n" +
                                    "=======================\n" +
                                    "Terima Kasih!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Masukkan angka yang benar!");
            }
        }
    }

    private void updateTampilanAntrean() {
        areaAntrean.setText("");
        int no = 1;
        for (Pesanan p : antreanPesanan) {
            areaAntrean.append(no + ". " + p.getInfoPesanan() + "\n");
            no++;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KatalogApp().setVisible(true));
    }
}