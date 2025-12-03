// File: Pesanan.java
public class Pesanan {
    String namaPembeli;
    Motor motorDibeli;

    public Pesanan(String namaPembeli, Motor motorDibeli) {
        this.namaPembeli = namaPembeli;
        this.motorDibeli = motorDibeli;
    }

    public String getInfoPesanan() {
        return "Pembeli: " + namaPembeli + " -> " + motorDibeli.nama;
    }
}