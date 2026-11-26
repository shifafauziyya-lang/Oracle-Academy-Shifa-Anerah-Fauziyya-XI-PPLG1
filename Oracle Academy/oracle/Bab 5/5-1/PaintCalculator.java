import java.util.Scanner;

public class PaintCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan tinggi ruangan (kaki): ");
        double height = scanner.nextDouble();
        
        System.out.print("Masukkan panjang ruangan (kaki): ");
        double length = scanner.nextDouble();
        
        System.out.print("Masukkan lebar ruangan (kaki): ");
        double width = scanner.nextDouble();
        
        // Luas 4 dinding = 2 * (panjang * tinggi + lebar * tinggi)
        double wallArea = 2 * (length * height + width * height);
        // Luas langit-langit = panjang * lebar
        double ceilingArea = length * width;
        
        double totalArea = wallArea + ceilingArea;
        
        // Kapasitas penutupan
        int bucket5LCovers = 1500; // sq ft
        int bucket1LCovers = 300;  // sq ft
        
        // Perhitungan jumlah ember optimal
        int buckets5L = (int) (totalArea / bucket5LCovers);
        double remainingArea = totalArea % bucket5LCovers;
        
        int buckets1L = (int) Math.ceil(remainingArea / bucket1LCovers);
        
        // Jika sisa membutuhkan lebih dari 3 ember 1L, lebih murah membeli 1 ember 5L ($15 vs $16)
        if (buckets1L >= 4) {
            buckets5L += 1;
            buckets1L = 0;
        }
        
        double totalCost = (buckets5L * 15) + (buckets1L * 4);
        
        System.out.println("\n--- HASIL PERHITUNGAN KEBUTUHAN CAT ---");
        System.out.println("Total Luas Permukaan (Dinding + Langit-langit): " + totalArea + " kaki persegi");
        System.out.println("Jumlah Ember 5 Liter ($15): " + buckets5L);
        System.out.println("Jumlah Ember 1 Liter ($4): " + buckets1L);
        System.out.println("Total Biaya Cat: $" + totalCost);
        
        scanner.close();
    }
}
