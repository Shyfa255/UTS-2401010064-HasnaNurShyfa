// Soal 2 – Encapsulation
class Course2 {
    private String courseName;
    private int credit;
    private String instructorName;

    public Course2(String courseName, int credit, String instructorName) {
        this.courseName = courseName;
        setCredit(credit);
        this.instructorName = instructorName;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        if (credit >= 0) {
            this.credit = credit;
        } else {
            System.out.println("❌ Nilai credit tidak boleh negatif!");
        }
    }

    public void displayInfo() {
        System.out.println("Nama Mata Kuliah : " + courseName);
        System.out.println("Jumlah SKS        : " + credit);
        System.out.println("Dosen Pengampu    : " + instructorName);
    }
}

//Penjelasan dan Pengujian Soal 2
public class Soal2 {
    public static void main(String[] args) {
        Course2 c2 = new Course2("Basis Data", 4, "Pak Andi");
        c2.displayInfo();

        System.out.println("\nMenguji encapsulation (input negatif):");
        c2.setCredit(-2);

        System.out.println("\nEncapsulation penting karena melindungi data agar tidak diubah langsung dari luar class.");
    }
}
