//Soal 1 - Class and Object
// Soal 1 – Class dan Object
class Course1 {
    String courseName;
    int credit;
    String instructorName;

    // Constructor
    public Course1(String courseName, int credit, String instructorName) {
        this.courseName = courseName;
        this.credit = credit;
        this.instructorName = instructorName;
    }

    // Method untuk menampilkan informasi
    public void displayInfo() {
        System.out.println(courseName + " (" + credit + " SKS) - " + instructorName);
    }
}

// File utama untuk mengetes Soal 1 dan Penjelasan
public class Soal1 {
    public static void main(String[] args) {
        Course1 course = new Course1("Pemrograman Berorientasi Objek", 3, "Bu Shyfa");
        course.displayInfo();

        System.out.println("\nPerbedaan Class dan Object:");
        System.out.println("- Class adalah blueprint atau rancangan.");
        System.out.println("- Object adalah hasil nyata dari class yang dapat digunakan.");
    }
}

