class Student {
    private String name;
    private int credits;
    private double gpa;
    private double qualityPoints;

    public Student(String name, int credits, double qualityPoints) {
        this.name = name;
        this.credits = credits;
        this.qualityPoints = qualityPoints;
        this.gpa = calculateGPA();
    }

    // Method 4a: Mengembalikan rata-rata IP saat ini
    public double calculateGPA() {
        if (credits == 0) return 0.0;
        return qualityPoints / credits;
    }

    // Method 4b: Menambah kredit & poin mutu baru, lalu memperbarui IP
    public void addCourse(int newCredits, double newQualityPoints) {
        this.credits += newCredits;
        this.qualityPoints += newQualityPoints;
        this.gpa = calculateGPA();
    }

    public void displayInfo() {
        System.out.printf("Nama: %-12s | Kredit: %d | Poin Mutu: %.0f | IPK (GPA): %.2f%n",
                name, credits, qualityPoints, gpa);
    }
}

public class StudentTest {
    public static void main(String[] args) {
        // Soal 5: 3 instance Student
        Student s1 = new Student("Mary Jones", 14, 46);
        Student s2 = new Student("John Stiner", 60, 173);
        Student s3 = new Student("Ari Samala", 31, 69);

        System.out.println("=== DATA AWAL MAHASISWA ===");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        // Soal 6: Tambah 13 kredit dan 52 poin mutu ke Ari Samala
        s3.addCourse(13, 52);
        System.out.println("=== SETELAH UPDATE ARI SAMALA (+13 Kredit, +52 Poin Mutu) ===");
        s3.displayInfo();
    }
}
