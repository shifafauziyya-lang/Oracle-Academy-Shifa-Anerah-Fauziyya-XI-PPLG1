import java.util.Scanner;
import java.util.InputMismatchException;

public class MatrixCalculator {
    private static Scanner scanner = new Scanner(System.in);
    private static int[][] matrixA;
    private static int[][] matrixB;
    private static boolean hasA = false;
    private static boolean hasB = false;

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== KALKULATOR MATRIKS ===");
            System.out.println("a. Masukkan Matriks A (2x2 / 3x3)");
            System.out.println("b. Masukkan Matriks B (2x2 / 3x3)");
            System.out.println("c. Tampilkan A + B");
            System.out.println("d. Tampilkan A - B");
            System.out.println("e. Tampilkan A * B");
            System.out.println("f. Keluar");
            System.out.print("Pilih menu (a-f): ");
            
            String menuInput = scanner.next();
            char choice = menuInput.toLowerCase().charAt(0);

            switch (choice) {
                case 'a':
                    matrixA = inputMatrix("A");
                    if (matrixA != null) hasA = true;
                    break;
                case 'b':
                    matrixB = inputMatrix("B");
                    if (matrixB != null) hasB = true;
                    break;
                case 'c':
                    if (checkMatrices()) addMatrices();
                    break;
                case 'd':
                    if (checkMatrices()) subtractMatrices();
                    break;
                case 'e':
                    if (checkMatrices()) multiplyMatrices();
                    break;
                case 'f':
                    exit = true;
                    System.out.println("Terima kasih telah menggunakan kalkulator matriks!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan masukkan huruf a sampai f.");
            }
        }
        scanner.close();
    }

    private static int[][] inputMatrix(String name) {
        int size = 0;
        
        // Validasi input ukuran agar tidak error jika diketik huruf
        while (true) {
            try {
                System.out.print("Masukkan ukuran matriks " + name + " (2 untuk 2x2, 3 untuk 3x3): ");
                size = scanner.nextInt();
                if (size == 2 || size == 3) {
                    break;
                } else {
                    System.out.println("Ukuran harus angka 2 atau 3!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Masukkan angka bulat (2 atau 3), bukan huruf/teks!");
                scanner.next(); // membersihkan input yang salah
            }
        }

        int[][] mat = new int[size][size];
        System.out.println("Masukkan elemen matriks " + name + " (" + size + "x" + size + "):");
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                while (true) {
                    try {
                        System.out.print(name + "[" + i + "][" + j + "]: ");
                        mat[i][j] = scanner.nextInt();
                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Masukkan angka berupa bilangan bulat!");
                        scanner.next(); // membersihkan input yang salah
                    }
                }
            }
        }
        return mat;
    }

    private static boolean checkMatrices() {
        if (!hasA || !hasB) {
            System.out.println("Error: Anda harus memasukkan Matriks A dan B terlebih dahulu!");
            return false;
        }
        if (matrixA.length != matrixB.length || matrixA[0].length != matrixB[0].length) {
            System.out.println("Error: Ukuran Matriks A dan B harus sama!");
            return false;
        }
        return true;
    }

    private static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println();
        }
    }

    private static void addMatrices() {
        int n = matrixA.length;
        int[][] res = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }
        System.out.println("\nHasil A + B:");
        printMatrix(res);
    }

    private static void subtractMatrices() {
        int n = matrixA.length;
        int[][] res = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[i][j] = matrixA[i][j] - matrixB[i][j];
            }
        }
        System.out.println("\nHasil A - B:");
        printMatrix(res);
    }

    private static void multiplyMatrices() {
        int n = matrixA.length;
        int[][] res = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[i][j] = 0;
                for (int k = 0; k < n; k++) {
                    res[i][j] += matrixA[i][k] * matrixB[k][j];
                }
            }
        }
        System.out.println("\nHasil A * B:");
        printMatrix(res);
    }
}