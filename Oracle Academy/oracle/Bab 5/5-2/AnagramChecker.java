import java.util.Arrays;
import java.util.Scanner;

public class AnagramChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan kata/frasa pertama: ");
        String str1 = scanner.nextLine();
        
        System.out.print("Masukkan kata/frasa kedua: ");
        String str2 = scanner.nextLine();
        
        // Membersihkan string: hapus non-huruf/angka dan ubah ke huruf kecil
        String cleanStr1 = str1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String cleanStr2 = str2.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        boolean isAnagram = true;
        
        if (cleanStr1.length() != cleanStr2.length()) {
            isAnagram = false;
        } else {
            char[] array1 = cleanStr1.toCharArray();
            char[] array2 = cleanStr2.toCharArray();
            
            // Mengurutkan karakter huruf
            Arrays.sort(array1);
            Arrays.sort(array2);
            
            // Membandingkan array hasil urutan
            isAnagram = Arrays.equals(array1, array2);
        }
        
        if (isAnagram) {
            System.out.println("\"" + str1 + "\" dan \"" + str2 + "\" ADALAH Anagram.");
        } else {
            System.out.println("\"" + str1 + "\" dan \"" + str2 + "\" BUKAN Anagram.");
        }
        
        scanner.close();
    }
}