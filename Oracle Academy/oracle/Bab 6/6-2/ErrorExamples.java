public class ErrorExamples {
    public static void main(String[] args) {
        // a. Syntax Error (Komentari baris ini agar kode bisa di-compile)
        // int x = 10  // Salah: Kurang titik koma (;) di akhir baris
        
        // b. Logic Error
        int alas = 5;
        int tinggi = 4;
        // Salah Rumus Logic: Seharusnya 0.5 * alas * tinggi, tapi ditulis penjumlahan
        double luasSalah = alas + tinggi; 
        System.out.println("Luas Segitiga (Salah Logika): " + luasSalah); // Hasil: 9.0 (Harusnya 10.0)

        // c. Exception (Runtime Error)
        int a = 10;
        int b = 0;
        int hasil = a / b; // Throw ArithmeticException: / by zero (Crash saat runtime)
    }
}

