import java.util.Scanner;

public class Mudah1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int b,j,p,l,t,tambahan;
        int h = 0 ;

        System.out.print("Masukkan jarak (Km) ");
        j = input.nextInt();
        System.out.print("Masukkan berat (Kg) ");
        b = input.nextInt();
        System.out.println("Masukkan panjang (cm) ");
        p = input.nextInt();
        System.out.println("Masukkan lebar (cm) ");
        l = input.nextInt();
        System.out.println("Masukkan tinggi (cm) ");
        t = input.nextInt();
        int v = p * l * t ;
        tambahan = 50000;

        if ( j <= 10 ){
            h = b * 4250 ;
            System.out.println("Biayanya adalah " + h );
        }
        if( j > 10 ){
            h = b * 6000;
            System.out.println("Biayanya adalah " + h);
        }
        if( v > 100 ){
            double hasil = tambahan + h ;
            System.out.println("Tapi karena melebihi 100cm^3 kamu di kenakan biaya tambahan yang totalnya adalah");
            System.out.println(hasil);
        }
        

    }
}
