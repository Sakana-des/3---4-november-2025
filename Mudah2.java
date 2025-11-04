import java.util.Scanner;

public class Mudah2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan angka ");
        int i = input.nextInt();
        if(i % 2 == 0) {
            System.out.println("Genap");
        }else{
            System.out.println("Ganjil");
        }
    }
}
