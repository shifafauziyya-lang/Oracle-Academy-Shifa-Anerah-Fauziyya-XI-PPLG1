import java.util.Scanner;

public class SecretDecoder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder decodedMessage = new StringBuilder();
        
        int count = 0;
        System.out.println("Masukkan 10 angka (satu per satu) untuk menguraikan pesan rahasia:");
        
        while (count < 10) {
            System.out.print("Angka ke-" + (count + 1) + ": ");
            int num = scanner.nextInt();
            
            char letter = ' ';
            boolean valid = true;
            
            switch (num) {
                case 1: letter = 'D'; break;
                case 2: letter = 'W'; break;
                case 3: letter = 'E'; break;
                case 4: letter = 'L'; break;
                case 5: letter = 'H'; break;
                case 6: letter = 'O'; break;
                case 7: letter = 'R'; break;
                default:
                    System.out.println("Angka belum terpecahkan dalam kode! Silakan masukkan angka baru.");
                    valid = false;
            }
            
            if (valid) {
                decodedMessage.append(letter);
                count++;
            }
        }
        
        System.out.println("\nPesan Hasil Dekode: " + decodedMessage.toString());
        scanner.close();
    }
}