class Vehicle {
    // Soal 1b: Static variables
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // Instance variables
    private String chassisNo;
    private String model;

    // Constructor
    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        System.out.println("Vehicle manufactured");
    }

    // Soal 3 & 4: Static Nested Class Engine yang meng-extend Vehicle
    public static class Engine extends Vehicle {
        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        // Soal 4b & 4c: Constructor meneruskan model ke super
        public Engine(String model) {
            super(model);
        }

        public static String getMAKE() {
            return MAKE;
        }

        public static int getCAPACITY() {
            return CAPACITY;
        }
    }

    // Getter & Setter
    public String getChassisNo() { return chassisNo; }
    public void setChassisNo(String chassisNo) { this.chassisNo = chassisNo; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    // Setter static untuk Soal 2a
    public static void setMake(String newMake) {
        MAKE = newMake;
    }

    // Soal 1k & 3g: Method toString()
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE +
               "\nThe model type is " + model +
               "\nThe chassis number is " + chassisNo +
               "\nThe engine make is " + Engine.getMAKE() +
               "\nThe engine capacity is " + Engine.getCAPACITY() + "cc";
    }
}

public class TestVehicle {
    public static void main(String[] args) {
        // Soal 1c
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        // Soal 1f - 1l
        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1.toString());

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2.toString());

        // Soal 2a & 2b: Mengubah static variable MAKE melalui vehicle2
        vehicle2.setMake("Seer");
        System.out.println("\n--- Setelah setMake('Seer') ---");
        System.out.println(vehicle1.toString());
        System.out.println(vehicle2.toString());

        // Soal 4d & 4e: Membuat object dari static nested class Engine
        Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune");
        System.out.println("\nVehicle number " + vehicle3.getChassisNo() + 
                           " is a " + vehicle3.getModel() + 
                           " model and has an engine capacity of " + 
                           Vehicle.Engine.getCAPACITY() + "cc");

        // Soal 1m: Total kendaraan
        System.out.println("\nNumber of vehicles manufactured: " + Vehicle.numVehicles);
    }
}