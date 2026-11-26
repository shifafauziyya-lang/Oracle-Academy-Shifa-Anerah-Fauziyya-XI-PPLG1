import java.util.Date;

class Person {
    private String firstName;
    private String middleName;
    private String lastName;
    private Date dateOfBirth;

    public Person(String firstName, String middleName, String lastName, Date dateOfBirth) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getLastName() { return lastName; }
    public String getName() { return firstName + " " + middleName + " " + lastName; }
    public Date getDateOfBirth() { return dateOfBirth; }
}

class Student extends Person {
    private String nim;
    private double gpa;
    private String major;
    private String degree;
    private int expectedGraduationYear;

    public Student(String firstName, String middleName, String lastName, Date dob,
                   String nim, String major, String degree, int gradYear) {
        super(firstName, middleName, lastName, dob);
        this.nim = nim;
        this.major = major;
        this.degree = degree;
        this.expectedGraduationYear = gradYear;
        this.gpa = 0.0;
    }

    // Method untuk administrator mengubah jurusan
    public void setMajor(String newMajor) {
        this.major = newMajor;
    }

    // Method menghitung IP dari array nilai huruf
    public void calculateGPA(String[] grades) {
        if (grades == null || grades.length == 0) {
            this.gpa = 0.0;
            return;
        }
        double totalPoints = 0.0;
        for (String grade : grades) {
            switch (grade.toUpperCase()) {
                case "A":  totalPoints += 4.0; break;
                case "A-": totalPoints += 3.67; break;
                case "B+": totalPoints += 3.33; break;
                case "B":  totalPoints += 3.0; break;
                case "B-": totalPoints += 2.67; break;
                case "C+": totalPoints += 2.33; break;
                case "C":  totalPoints += 2.0; break;
                case "D":  totalPoints += 1.0; break;
                default:   totalPoints += 0.0; break;
            }
        }
        this.gpa = totalPoints / grades.length;
    }

    public String getNim() { return nim; }
    public double getGpa() { return gpa; }
    public String getMajor() { return major; }
    public String getDegree() { return degree; }
    public int getExpectedGraduationYear() { return expectedGraduationYear; }
}

public class UniversityTest {
    public static void main(String[] args) {
        Student mhs = new Student("Budi", "Santoso", "Wijaya", new Date(),
                "2026001", "Ilmu Komputer", "Sarjana", 2028);
        String[] nilaiSemester = {"A", "A-", "B+", "A"};
        mhs.calculateGPA(nilaiSemester);

        System.out.println("Mahasiswa: " + mhs.getName() + " (" + mhs.getNim() + ")");
        System.out.println("Jurusan: " + mhs.getMajor() + " | Gelar: " + mhs.getDegree());
        System.out.printf("IPK (GPA): %.2f%n", mhs.getGpa());
    }
}