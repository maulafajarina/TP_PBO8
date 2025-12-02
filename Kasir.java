package TugasPraktikum8;

public class Kasir {
    int harga;
    int jumlah;
    double diskon;

    // Constructor 1: hanya harga
    public Kasir(int harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Constructor 2: harga + jumlah
    public Kasir(int harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Constructor 3: harga + jumlah + diskon
    public Kasir(int harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    // Method menghitung total
    public double total() {
        double subtotal = harga * jumlah;
        return subtotal - (subtotal * diskon);
    }
}
