import java.util.Scanner;
public class uklganjil2 {
    
    public static void main (String[] args) {
        
        Scanner input = new Scanner(System.in);;
    // Soal Nomor 2
        System.out.println("Program Menentukkan Uang Pecahan yang Dibutuhkan dari yang Terbesar hingga Terkecil");
        System.out.println("Masukkan Nominal Uang Rupiah Anda : ");
        int nom = input.nextInt();

        int[] pecahan = {100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
        System.out.println("Uang Pecahan dari Nominal " + nom + " adalah : ");

        for (int i = 0 ; i<pecahan.length ; i++) {
            if(nom>=pecahan[i]){
                int jumlah = nom/pecahan[i];
                nom = nom % pecahan[i];

        if(i<6){
            System.out.println(jumlah + " lembar pecahan " + pecahan[i] + " rupiah");
        }else{
            System.out.println(jumlah + " koin pecahan " + pecahan[i] + " rupiah");
        }
                   
            }
        }

    }
}
