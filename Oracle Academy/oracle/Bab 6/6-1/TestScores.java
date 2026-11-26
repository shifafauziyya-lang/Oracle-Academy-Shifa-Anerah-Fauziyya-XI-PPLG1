import java.util.Scanner;

public class TestScores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] scores = new double[5];
        double sum = 0;

        System.out.println("Masukkan 5 nilai tes (0-100):");
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Nilai tes ke-" + (i + 1) + ": ");
            scores[i] = scanner.nextDouble();
            sum += scores[i];
        }

        double average = sum / scores.length;
        System.out.println("\nRata-rata nilai tes mahasiswa: " + average);

        scanner.close();
    }
}
