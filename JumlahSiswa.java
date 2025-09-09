import java.util.Scanner;

public class JumlahSiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan jumlah siswa: ");
        int JumlahSiswa = input.nextInt();
        int temp = 0;
        int Nilai;

        
        for (int i = 1; i <= JumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke- " +i);
            Nilai = input.nextInt();
            temp += Nilai;
        }
        System.out.println();
        System.out.println("Rata-rata nilai siswa: " + (temp / JumlahSiswa));
    }
    
}
