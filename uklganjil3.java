import java.util.Scanner;
import java.util.Random;

public class uklganjil3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Selamat Datang di Program Kuis Random Perkalian, Pembagian dan Modulus");

        String[] operator = { "*", "/", "%", "+" };
        boolean lanjut = true;

        while (lanjut) {
            int bil1 = rand.nextInt(100) + 1;
            int bil2 = rand.nextInt(99) + 1; 
            String op = operator[rand.nextInt(operator.length)];

            if (op.equals("/")) {
                if (bil1 < bil2) {
                    int temp = bil1;
                    bil1 = bil2;
                    bil2 = temp;
                }
            }

            int hasil = 0;
            switch (op) {
                case "*":
                    hasil = bil1 * bil2;
                    break;
                case "/":
                    hasil = bil1 / bil2;
                    break;
                case "%":
                    hasil = bil1 % bil2;
                    break;
                case "+":
                    hasil = bil1 + bil2;
            }

            System.out.println(bil1 + " " + op + " " + bil2 + " = ");
            int jawaban = input.nextInt();

            if (jawaban == hasil) {
                System.out.println("Selamat Jawaban Anda Benar yaitu " + hasil);
            } else {
                System.out.println("Jawaban Anda Kurang Tepat, hasil yang benar adalah " + hasil);
            }

            System.out.println("Apakah anda ingin lanjut mengerjakan ? (ya/tidak)");
            String lagi = input.next();

            if (lagi.equalsIgnoreCase("tidak")) {
                lanjut = false;
                System.out.println("Terimakasih Telah Mengerjakan Quiz");
            }
        }
    }
}

// Mengubah agar ketika terjadi pembagian bilangan 1 akan selalu lebih besar dibandingkan bilangan 2