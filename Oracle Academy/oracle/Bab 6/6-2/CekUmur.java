import java.util.Scanner;
import java.util.InputMismatchException;

public class CekUmur {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Masukkan umur Anda: ");
            int age = scanner.nextInt();
            System.out.println("Umur Anda: " + age);

        } catch (InputMismatchException e) {
            System.out.println("Error: Input harus berupa angka bulat!");
        } finally {
            scanner.close();
        }
    }
}