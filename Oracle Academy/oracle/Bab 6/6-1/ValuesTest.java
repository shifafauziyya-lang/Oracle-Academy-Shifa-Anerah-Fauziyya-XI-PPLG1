public class ValuesTest {
    public static void main(String[] args) {
        // Deklarasi dan inisialisasi array byte satu dimensi berukuran 10
        byte[] values = new byte[10];
        
        // Mengisi setiap elemen array dengan nilai 1 menggunakan for loop
        for (int i = 0; i < values.length; i++) {
            values[i] = 1;
        }
        
        // Menampilkan hasil isi array ke terminal agar bisa dilihat
        System.out.println("Isi dari array 1D values:");
        for (int i = 0; i < values.length; i++) {
            System.out.println("values[" + i + "] = " + values[i]);
        }
    }
}