import java.util.Scanner;
import java.lang.Math;

public class Sedang2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int r,t;
        double PI = Math.PI;

        System.out.println("Masukkan jari jari ");
        r = input.nextInt();
        System.out.println("Masukkan tinggi ");
        t = input.nextInt();

        double hasil = r * r * t * PI;
        System.out.println("Jawabannya adalah " + hasil);
    }

}