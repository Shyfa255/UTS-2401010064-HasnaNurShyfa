//Soal 3 - Relationship (Aggregation)
//Soal 3 - Relationship (Aggregation)
import java.util.List;
import java.util.ArrayList;

class Course {
    String courseName;
    String courseCode;

    public Course(String courseName, String courseCode) {
        this.courseName = courseName;
        this.courseCode = courseCode;
    }

    public void displayInfo() {
        System.out.println("Mata Kuliah: " + courseName + " (" + courseCode + ")");
    }
}

class StudentCourse {
    String name;
    String studentId;
    List<Course> courses; // hubungan aggregation

    public StudentCourse(String name, String studentId, List<Course> courses) {
        this.name = name;
        this.studentId = studentId;
        this.courses = courses;
    }

    public void showCourses() {
        System.out.println("Mahasiswa: " + name);
        for (Course c : courses) {
            c.displayInfo();
        }
    }
}

public class Soal3 {
    public static void main(String[] args) {
        // buat beberapa course
        Course c1 = new Course("Pemrograman Java", "IF101");
        Course c2 = new Course("Sistem Operasi", "IF102");

        // masukkan ke list
        List<Course> courseList = new ArrayList<>();
        courseList.add(c1);
        courseList.add(c2);

        // buat student yang mengambil beberapa course
        StudentCourse s1 = new StudentCourse("Hasna", "2401010064", courseList);

        // tampilkan data
        s1.showCourses();
    }
}

// Penjelasan:
// Hubungan antara StudentCourse dan Course disebut aggregation.
// Artinya, StudentCourse “memiliki” beberapa Course, tapi Course tetap bisa ada tanpa StudentCourse.
// Jadi ini hubungan “memiliki”, bukan “bagian dari”.
// Contoh: satu mahasiswa bisa punya banyak mata kuliah.
