import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

public class uklganjil5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        ArrayList<Integer> apemain = new ArrayList<Integer>();
        ArrayList<Integer> akomp = new ArrayList<Integer>();

        System.out.println("Selamat Datang di Game Lempar Dadu !!! ");
        System.out.println("Pada Permainan Ini Siapa yang Mendapatkan 5 Poin Tercepat Dialah yang Akan Menang");
        System.out.println();

        Boolean lanjut = true;
        int dadupemain = 0;
        int scorepemain = 0;
        int scorekomp = 0;

        while (lanjut == true) {
            System.out.println();
            System.out.println("Ketika Angka 1 untuk melempar dadu ");
            System.out.println();
            int acakpemain = input.nextInt();
            if (acakpemain == 1) {
                System.out.println("Masukkan Nilai Dadu : ");
                dadupemain = input.nextInt();
                if (dadupemain>6) {
                    System.out.println("eror");
                    lanjut=false;
                    break;
                }
                apemain.add(dadupemain);
                System.out.println("Angka mu adalah " + dadupemain);
                System.out.println();
            }

            System.out.println("Komputer melakukan lemparan dadu");
            int dadukomputer = rand.nextInt(6) + 1;
            akomp.add(dadukomputer);
            System.out.println("Angka dadu komputer adalah " + dadukomputer);

            System.out.println();
            System.out.println("Angka Dadumu " + dadupemain + " : " + "Angka Dadu Komputer " + dadukomputer);

            if (dadukomputer < dadupemain) {
                System.out.println("Kamu Menang  di Ronde Ini");
                System.out.println();
                scorepemain++;
                System.out.println("Scoremu : " + scorepemain);
                System.out.println("Skor Komputer : " + scorekomp);
            }
            if (dadukomputer > dadupemain) {
                System.out.println("Komputer Menang di Ronde Ini");
                System.out.println();
                scorekomp++;
                System.out.println("Scoremu : " + scorepemain);
                System.out.println("Skor Komputer : " + scorekomp);
            }
            if (dadukomputer == dadupemain) {
                System.out.println("Ronde Ini Seri !!!");
                System.out.println();
                System.out.println("Scoremu : " + scorepemain);
                System.out.println("Skor Komputer : " + scorekomp);
            }

            if (scorekomp == 5) {
                System.out.println("Permainan berakhir, Komputer Menang");
                lanjut = false;
                System.out.println("Riwayat Peleparan : " + apemain);
                System.out.println("Riwayat Peleparan : " + akomp);

            }
            if (scorepemain == 5) {
                System.out.println("Permainan berakhir, Kamu Menang");
                lanjut = false;
                System.out.println("Riwayat Peleparan : " + apemain);
                System.out.println("Riwayat Peleparan : " + akomp);
            }

        }

    }
}
