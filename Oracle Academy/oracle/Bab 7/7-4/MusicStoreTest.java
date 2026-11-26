class Instrument {
    private boolean onSale;
    private double price;
    private int numInStock;

    public Instrument(double price, int numInStock, boolean onSale) {
        this.price = price;
        this.numInStock = numInStock;
        this.onSale = onSale;
    }

    public double getPrice() {
        if (onSale) {
            return price * 0.85; // Diskon 15% jika sedang onSale
        }
        return price;
    }

    public double applyEmployeeDiscount() {
        return getPrice() * 0.75; // Diskon karyawan 25% (bayar 75%)
    }

    public boolean getOnSale() { return onSale; }
    public void setOnSale(boolean onSale) { this.onSale = onSale; }
    public void setPrice(double price) { this.price = price; }
    public int getNumInStock() { return numInStock; }
    public void setNumInStock(int numInStock) { this.numInStock = numInStock; }
}

class StringInstrument extends Instrument {
    private int numStrings;

    public StringInstrument(double price, int numInStock, boolean onSale, int numStrings) {
        super(price, numInStock, onSale);
        this.numStrings = numStrings;
    }

    public int getNumStrings() { return numStrings; }
    public void setNumStrings(int numStrings) { this.numStrings = numStrings; }
}

class Guitar extends StringInstrument {
    private boolean isElectric;

    public Guitar(double price, int numInStock, boolean onSale, int numStrings, boolean isElectric) {
        super(price, numInStock, onSale, numStrings);
        this.isElectric = isElectric;
    }

    public boolean getIsElectric() { return isElectric; }
}

public class MusicStoreTest {
    public static void main(String[] args) {
        Guitar gitarListrik = new Guitar(2000000, 5, true, 6, true);
        System.out.println("Harga setelah diskon OnSale (15%): Rp " + gitarListrik.getPrice());
        System.out.println("Harga khusus karyawan (+25%): Rp " + gitarListrik.applyEmployeeDiscount());
    }
}
