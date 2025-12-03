// Jika IntelliJ membuatkan tulisan "package ...;" di baris paling atas, JANGAN DIHAPUS.
// Paste kode ini DI BAWAH baris package (kalau ada).

import java.util.ArrayList;

// --- MULAI COPY DARI SINI ---

// Modul: OOP I (Class & Object)
public class Motor {
    String nama;
    int harga;
    String cc;

    // Constructor
    public Motor(String nama, int harga, String cc) {
        this.nama = nama;
        this.harga = harga;
        this.cc = cc;
    }

    // Method untuk menampilkan info dasar
    public String getInfo() {
        return "Nama: " + nama + "\nHarga: Rp" + harga + "\nMesin: " + cc;
    }
}

// Modul: OOP II (Inheritance) - Anak dari Class Motor
class MotorMatic extends Motor {
    String bagasi;

    public MotorMatic(String nama, int harga, String cc, String bagasi) {
        super(nama, harga, cc); // Mengambil atribut induk
        this.bagasi = bagasi;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nBagasi: " + bagasi + " Liter (Matic)";
    }
}

class MotorSport extends Motor {
    String fairing;

    public MotorSport(String nama, int harga, String cc, String fairing) {
        super(nama, harga, cc);
        this.fairing = fairing;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nTipe Fairing: " + fairing + " (Sport)";
    }
}