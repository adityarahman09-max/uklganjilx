
import java.util.Scanner;
public class uklganjil1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Soal Nomor 1
        System.out.println("Program Menentukkan Bilangan Prima atau Bukan");
        System.out.print("Masukkan sebuah bilangan : ");
        int number = input.nextInt();

        if (prima(number)) {
            System.out.println("Bilangan " + number + " adalah bilangan prima.");
        } else {
            System.out.println("Bilangan " + number + " bukan bilangan prima.");
        }

        System.out.println("Masukkan Rangenya : ");
        int range = input.nextInt();

        for (int i = 2; i<=range ; i++){

        if(prima(i)){
            System.out.println(i + " Prima");
        } else {
            System.out.println(i);
        }
    
        }
        
    }
    public static boolean prima (int number){
        
            if(number<=1){
                return false;
            }else{
                for (int i = 2 ; i <= Math.sqrt(number) ; i++)
                    if(number%i == 0){
                    return false;
                    }
            }
            return true;
        }
 }


