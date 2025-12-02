package TugasPraktikum8;

public class NilaiBerpangkat {
    public static void main(String[] args) {

        int angka = 2;
        int pangkat = 5;
        int hasil = 1;

        for (int i = 1; i <= pangkat; i++) {
            hasil *= angka;
        }

        System.out.println(angka + "^" + pangkat + " = " + hasil);
    }
}
