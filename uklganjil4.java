import java.util.Scanner;
import java.util.ArrayList;

public class uklganjil4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> array = new ArrayList<>();

        System.out.println("Selamat Datang di Pengecekan Nomor Duplikat");
        System.out.println("Berapa Banyak Angka yang Ingin Kamu Masukkan Kedalam Array ?");
        int narrray = input.nextInt();

        for (int i = 1; i <= narrray; i++) {
            System.out.print("Masukkan Angka ke-" + i + ": ");
            int angka = input.nextInt();
            array.add(angka);
        }

        System.out.println("Isi Array: " + array);

        boolean adaDuplikat = false;
        System.out.println("Hasil Pengecekan Duplikat:");

        for (int i = 0; i < array.size(); i++) {
            int angka = array.get(i);
            int count = 0;

            for (int j = 0; j < array.size(); j++) {
                if (array.get(j) == angka) {
                    count++;
                }
            }

            if (count > 1 && i == array.indexOf(angka)) {
                adaDuplikat = true;
                System.out.println("Angka " + angka + " sebanyak " + count + " kali");
            }
        }

        if (!adaDuplikat) {
            System.out.println("Tidak Ada Angka yang Terduplikat");
        }
    }
}

// menampilkan berapa banyak angka itu terduplikat
