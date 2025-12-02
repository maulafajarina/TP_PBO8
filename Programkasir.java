package TugasPraktikum8;

public class Programkasir {
    public static void main(String[] args) {
        
        // Constructor 1 (harga saja)
        Kasir k1 = new Kasir(10000);
        System.out.println("Total 1 = " + k1.total());

        // Constructor 2 (harga + jumlah)
        Kasir k2 = new Kasir(10000, 3);
        System.out.println("Total 2 = " + k2.total());

        // Constructor 3 (harga + jumlah + diskon)
        Kasir k3 = new Kasir(10000, 3, 0.10);
        System.out.println("Total 3 = " + k3.total());
    }
}
    

