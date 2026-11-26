public class MatrixTest {
    public static void main(String[] args) {
        // Deklarasi dan inisialisasi array dua dimensi matrix (4 baris, 3 kolom) bernilai 5
        long[][] matrix = new long[4][3];
        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = 5;
            }
        }
        
        // Menampilkan isi matriks ke layar agar bisa dilihat saat di-run
        System.out.println("Isi array 2D matrix (4x3):");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println(); // Pindah baris ke bawah
        }
    }
}