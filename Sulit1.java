import java.util.Scanner;

public class Sulit1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mulai = 1;
        int temp = 0;

        System.out.println("Masukkan jumlah siswa ");
        int sis = input.nextInt();

        while(mulai <= sis){
            System.out.println("Masukkan nilai siswa " + mulai );
            int nilai = input.nextInt();
            temp += nilai;
            mulai++;
        }
        
        double rata = temp / sis;
        System.out.println("Rata rata kelas ini adalah " + rata);
    }
    
}
