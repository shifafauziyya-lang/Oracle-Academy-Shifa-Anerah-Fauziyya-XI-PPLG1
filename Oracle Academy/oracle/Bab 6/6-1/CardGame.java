import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Card {
    String suit, name;
    int points;

    Card(int suitNum, int nameNum) {
        this.suit = getSuit(suitNum);
        this.name = getName(nameNum);
        this.points = getPoints(nameNum);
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
        if (n == 1) return 11; // Ace dihitung 11 di awal (fitur c)
        if (n >= 10) return 10; // Jack, Queen, King bernilai 10
        return n;
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }
}

class Deck {
    List<Card> cardArray = new ArrayList<>();

    Deck() {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 13; j++) {
                cardArray.add(new Card(i, j));
            }
        }
    }

    // Fitur a: Method shuffle
    public void shuffle() {
        Collections.shuffle(cardArray);
        System.out.println("[Deck telah diacak]");
    }

    public Card dealCard() {
        if (cardArray.isEmpty()) return null;
        return cardArray.remove(0);
    }
}

class Hand {
    List<Card> cards = new ArrayList<>();

    public void addCard(Card c) {
        if (c != null && cards.size() < 5) {
            cards.add(c);
        }
    }

    // Fitur c: Hitung total poin & evaluasi Ace (11 menjadi 1 jika > 21)
    public int getPoints() {
        int total = 0;
        int aceCount = 0;

        for (Card c : cards) {
            total += c.points;
            if (c.name.equals("Ace")) aceCount++;
        }

        while (total > 21 && aceCount > 0) {
            total -= 10; // Ubah nilai Ace dari 11 menjadi 1
            aceCount--;
        }
        return total;
    }

    public void displayHand(String owner) {
        System.out.println("\n" + owner + " Hand:");
        for (Card c : cards) {
            System.out.println(" - " + c);
        }
        System.out.println("Total Poin: " + getPoints());
    }

    public int size() {
        return cards.size();
    }
}

public class CardGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deck deck = new Deck();
        deck.shuffle();

        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        // Bagi 2 kartu pertama
        playerHand.addCard(deck.dealCard());
        playerHand.addCard(deck.dealCard());

        dealerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard());

        // Giliran Pemain
        boolean playerTurn = true;
        while (playerTurn) {
            playerHand.displayHand("Pemain");

            if (playerHand.getPoints() >= 21 || playerHand.size() >= 5) {
                break;
            }

            String choice = "";
            while (true) {
                System.out.print("Apakah Anda ingin kartu lagi? (y/n): ");
                choice = scanner.next().trim();
                if (choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("yes") || 
                    choice.equalsIgnoreCase("n") || choice.equalsIgnoreCase("no")) {
                    break;
                }
                System.out.println("Input tidak valid! Masukkan hanya 'y' atau 'n'.");
            }

            if (choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("yes")) {
                playerHand.addCard(deck.dealCard());
            } else {
                playerTurn = false;
            }
        }

        int playerPoints = playerHand.getPoints();

        // Giliran Dealer (Fitur d: Dealer ambil kartu jika < 16)
        if (playerPoints <= 21) {
            while (dealerHand.getPoints() < 16 && dealerHand.size() < 5) {
                dealerHand.addCard(deck.dealCard());
            }
        }

        dealerHand.displayHand("Dealer");

        // Evaluasi Pemenang
        int dealerPoints = dealerHand.getPoints();
        System.out.println("\n=== HASIL PERTANDINGAN ===");
        if (playerPoints > 21) {
            System.out.println("Poin Anda melebih 21! Anda Kalah.");
        } else if (dealerPoints > 21) {
            System.out.println("Dealer melebih 21! Anda MENANG!");
        } else if (playerPoints > dealerPoints) {
            System.out.println("Poin Anda lebih tinggi! Anda MENANG!");
        } else if (playerPoints < dealerPoints) {
            System.out.println("Dealer memiliki poin lebih tinggi. Anda Kalah.");
        } else {
            System.out.println("Hasil Seri (Push)!");
        }

        scanner.close();
    }
}