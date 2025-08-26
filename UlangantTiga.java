import java.util.Scanner;

public class UlangantTiga{
    public static void main(String[] args) {
        double KonversikanDollar,Mengkonversi=0;

        Scanner input = new Scanner (System.in);
        System.out.println("Masukkan jumlah rupiah yang ingin di konversikan");
        KonversikanDollar = input.nextDouble();

        if (KonversikanDollar > 1) {
        Mengkonversi = KonversikanDollar /(15000);
        }


        System.out.println("Hasil dollar yang kamu konversi: "+Mengkonversi);
        
    }
}