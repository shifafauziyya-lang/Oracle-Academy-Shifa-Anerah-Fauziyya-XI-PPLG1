class Shape {
    private int numSides;
    private boolean regular;

    // Constructor 1 (Default)
    public Shape() {
        this.numSides = 4;
        this.regular = true;
    }

    // Constructor 2 (Berparameter)
    public Shape(int numSides, boolean regular) {
        this.numSides = numSides;
        this.regular = regular;
    }

    // Getter & Setter
    public int getNumSides() {
        return numSides;
    }

    public void setNumSides(int numSides) {
        this.numSides = numSides;
    }

    public boolean isRegular() {
        return regular;
    }

    public void setRegular(boolean regular) {
        this.regular = regular;
    }
}

public class ShapeTest {
    public static void main(String[] args) {
        Shape kotak = new Shape();
        Shape segitiga = new Shape(3, false);
        System.out.println("Bentuk 1: " + kotak.getNumSides() + " sisi, beraturan: " + kotak.isRegular());
        System.out.println("Bentuk 2: " + segitiga.getNumSides() + " sisi, beraturan: " + segitiga.isRegular());
    }
}
