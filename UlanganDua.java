
import java.util.Scanner;

public class UlanganDua {
    public static void main(String[] args) {
        double MasaSewa,HargaSewa=0;
        
        Scanner input = new Scanner(System.in);
        System.out.println("Berapa lama ingin menyewa");
        MasaSewa = input.nextDouble();

        if (MasaSewa > 1) {
        HargaSewa = MasaSewa *(25000);
        }

        System.out.println("Total Harga Sewa "+HargaSewa);
    }
}
