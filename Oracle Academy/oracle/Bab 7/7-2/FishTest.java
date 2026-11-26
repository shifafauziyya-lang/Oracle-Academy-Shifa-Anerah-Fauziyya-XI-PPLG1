class Fish {
    // Soal 1: Instance variable
    String name;
    String typeOfFish;
    int friendliness;

    // Soal 2: Constructor tanpa argument
    public Fish() {
        this.name = "Unnamed";
        this.typeOfFish = "Unknown";
        this.friendliness = 3;
    }

    // Soal 3: Constructor dengan parameter
    public Fish(String t, int f) {
        this.name = "Unnamed";
        this.typeOfFish = t;
        this.friendliness = f;
    }

    // Constructor tambahan dengan nama (untuk Soal 6)
    public Fish(String name, String t, int f) {
        this.name = name;
        this.typeOfFish = t;
        this.friendliness = f;
    }

    // Soal 5: Method getFriendliness()
    public int getFriendliness() {
        return friendliness;
    }

    public String toString() {
        return name + " (" + typeOfFish + ", Tingkat Keramahan: " + friendliness + ")";
    }
}

public class FishTest {
    // Soal 7 & 8: Modifikasi nicestFish menjadi variable argument (varargs)
    public static Fish nicestFish(Fish... fishes) {
        if (fishes.length == 0) return null;
        Fish temp = fishes[0];
        for (Fish f : fishes) {
            if (f.getFriendliness() > temp.getFriendliness()) {
                temp = f;
            }
        }
        return temp;
    }

    public static void main(String[] args) {
        // Soal 6: Inisialisasi 2 ikan baru
        Fish amber = new Fish("Amber", "AngelFish", 5);
        Fish james = new Fish("James", "Guppy", 3);

        // Soal 9: Uji method nicestFish()
        Fish palingRamah = nicestFish(amber, james);
        System.out.println("Ikan yang paling ramah adalah: " + palingRamah);
    }
}
