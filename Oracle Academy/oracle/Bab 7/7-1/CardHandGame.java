import java.util.ArrayList;
import java.util.Scanner;

class Card {
    String suit, name;
    int points;

    Card(int n1, int n2) {
        suit = getSuit(n1);
        name = getName(n2);
        points = getPoints(n2);
    }

    private String getSuit(int n) {
        switch (n) {
            case 1: return "Hearts";
            case 2: return "Diamonds";
            case 3: return "Clubs";
            case 4: return "Spades";
            default: return "Unknown";
        }
    }

    private String getName(int n) {
        switch (n) {
            case 1: return "Ace";
            case 11: return "Jack";
            case 12: return "Queen";
            case 13: return "King";
            default: return String.valueOf(n);
        }
    }

    private int getPoints(int n) {
        if (n == 1) return 11;
        if (n >= 10) return 10;
        return n;
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }
}

public class CardHandGame {
    public static Card drawRandomCard() {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        return new Card(suitNumber, faceNumber);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Card> hand = new ArrayList<>();

        // Soal 7: Tambahkan 2 kartu acak pertama
        hand.add(drawRandomCard());
        hand.add(drawRandomCard());

        while (true) {
            int totalPoints = 0;
            System.out.println("=== KARTU DI TANGAN ANDA (" + hand.size() + " kartu) ===");
            for (Card c : hand) {
                System.out.println(" - " + c + " (" + c.points + " poin)");
                totalPoints += c.points;
            }
            System.out.println("Total Poin Saat Ini: " + totalPoints);

            // Soal 8c: Berhenti jika poin > 21 atau jumlah kartu mencapai 5
            if (totalPoints > 21) {
                System.out.println("Total poin melebihi 21! Permainan berakhir.");
                break;
            }
            if (hand.size() >= 5) {
                System.out.println("Anda sudah mencapai batas maksimal 5 kartu! Permainan berakhir.");
                break;
            }

            // Soal 8b: Tanya pengguna apakah ingin kartu lagi
            System.out.print("Apakah Anda ingin mengambil kartu lagi? (y/n): ");
            String answer = scanner.next();
            if (answer.equalsIgnoreCase("y")) {
                hand.add(drawRandomCard());
            } else {
                System.out.println("Anda berhenti mengambil kartu. Total akhir: " + totalPoints + " poin.");
                break;
            }
        }
        scanner.close();
    }
}
