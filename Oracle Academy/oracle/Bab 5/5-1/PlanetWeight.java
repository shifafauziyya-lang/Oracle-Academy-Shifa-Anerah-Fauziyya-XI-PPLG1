import java.util.Scanner;

public class PlanetWeight {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan berat badan Anda di Bumi (lbs): ");
        double earthWeight = scanner.nextDouble();
        
        System.out.println("\n--- MENU PLANET ---");
        System.out.println("1. Merkurius");
        System.out.println("2. Venus");
        System.out.println("3. Mars");
        System.out.println("4. Jupiter");
        System.out.println("5. Saturnus");
        System.out.println("6. Uranus");
        System.out.println("7. Neptunus");
        System.out.print("Pilih nomor planet (1-7): ");
        int choice = scanner.nextInt();
        
        double targetWeight = 0;
        String planetName = "";
        boolean valid = true;
        
        switch (choice) {
            case 1: planetName = "Merkurius"; targetWeight = earthWeight * 0.38; break;
            case 2: planetName = "Venus"; targetWeight = earthWeight * 0.91; break;
            case 3: planetName = "Mars"; targetWeight = earthWeight * 0.38; break;
            case 4: planetName = "Jupiter"; targetWeight = earthWeight * 2.36; break;
            case 5: planetName = "Saturnus"; targetWeight = earthWeight * 0.92; break;
            case 6: planetName = "Uranus"; targetWeight = earthWeight * 0.89; break;
            case 7: planetName = "Neptunus"; targetWeight = earthWeight * 1.13; break;
            default:
                System.out.println("Pilihan planet tidak valid!");
                valid = false;
        }
        
        if (valid) {
            System.out.println("Your weight on " + planetName + " is " + targetWeight + " lbs.");
        }
        scanner.close();
    }
}