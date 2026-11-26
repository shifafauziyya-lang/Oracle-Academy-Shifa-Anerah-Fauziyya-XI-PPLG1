class Animal {
    int weight, height;
    double speed;

    Animal() {
        weight = 50;
        height = 4;
        speed = 2; // miles per hour
    }

    Animal(int w, int h, int s) {
        weight = w;
        height = h; // Diperbaiki dari h = height
        speed = s;
    }

    public double getTime(double miles) {
        return miles / speed;
    }

    public int getWeight() { return weight; }
    public int getHeight() { return height; }
    public double getSpeed() { return speed; }
}

public class AnimalTest {
    public static void main(String[] args) {
        Animal animal1 = new Animal();
        Animal animal2 = new Animal(120, 6, 15);

        System.out.println("Animal #1 memiliki kecepatan " + animal1.getSpeed());
        System.out.println("Animal #2 memiliki kecepatan " + animal2.getSpeed());
    }
}
