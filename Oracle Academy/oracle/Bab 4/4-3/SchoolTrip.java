import java.util.Scanner;

public class SchoolTrip {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan total jumlah siswa yang mendaftar: ");
        int totalPeople = scanner.nextInt();
        
        int busCapacity = 45;
        
        // Pembagian integer untuk menentukan bus yang terisi penuh
        int busesNeeded = totalPeople / busCapacity;
        
        // Sisa siswa yang harus naik van menggunakan operator modulo (%)
        int vanPeople = totalPeople % busCapacity;
        
        System.out.println("Jumlah bus yang diperlukan (penuh): " + busesNeeded);
        System.out.println("Total orang yang harus naik van: " + vanPeople);
        
        scanner.close();
    }
}
