public class Student {
    // Instance variables
    private String fName;
    private String lName;
    private String stuId;
    private String stuStatus;

    // Constructor
    public Student(String fName, String lName, String stuId, String stuStatus) {
        this.fName = fName;
        this.lName = lName;
        this.stuId = stuId;
        this.stuStatus = stuStatus;
    }

    // Method untuk menampilkan informasi mahasiswa
    public void displayInfo() {
        System.out.println("Student Name: " + fName + " " + lName);
        System.out.println("Student ID: " + stuId);
        System.out.println("Student Status: " + stuStatus);
    }

    // Membuat objek Student baru untuk testing
    public static void main(String[] args) {
        Student student1 = new Student("Lisa", "Palombo", "123456789", "Active");
        student1.displayInfo();
    }
}
