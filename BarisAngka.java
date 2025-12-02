package TugasPraktikum8;


public class BarisAngka {
    public static void tampilkan(int[] deret) {
        for (int d : deret) {
            System.out.print(d + " ");
        }
    }

    public static void main(String[] args) {

        int[] angka = {6, 12, 24, 48, 96};

        tampilkan(angka); // pass by reference
    }
}
    

