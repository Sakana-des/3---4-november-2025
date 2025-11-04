import java.util.Scanner;

public class Sedang1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan angka" );
        int angka = input.nextInt();
        int faktor = 1;

        for (int i = 1; i <= angka; i++) {
            faktor *= i ;
        }
            System.out.println(faktor);
    }
    
}
