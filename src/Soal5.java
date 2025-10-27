// Soal 5 – Abstract Class & Interface

abstract class Assessment {
    abstract double calculateFinalScore();
}

class Exam extends Assessment {
    double midScore, finalScore;

    public Exam(double midScore, double finalScore) {
        this.midScore = midScore;
        this.finalScore = finalScore;
    }

    @Override
    double calculateFinalScore() {
        return (midScore + finalScore) / 2;
    }
}

class Assignment extends Assessment {
    double score;

    public Assignment(double score) {
        this.score = score;
    }

    @Override
    double calculateFinalScore() {
        return score;
    }
}

interface Gradable {
    String getGrade();
}

class Report implements Gradable {
    double score;

    public Report(double score) {
        this.score = score;
    }

    @Override
    public String getGrade() {
        if (score >= 85) return "A";
        else if (score >= 70) return "B";
        else if (score >= 55) return "C";
        else return "D";
    }
}

//Penjelasan dan Pengujian Soal 5
public class Soal5 {
    public static void main(String[] args) {
        Exam exam = new Exam(80, 90);
        Assignment tugas = new Assignment(75);
        Report report = new Report(83);

        System.out.println("Nilai akhir ujian : " + exam.calculateFinalScore());
        System.out.println("Nilai tugas       : " + tugas.calculateFinalScore());
        System.out.println("Grade akhir       : " + report.getGrade());

        System.out.println("\nPenjelasan:");
        System.out.println("- Abstract class digunakan untuk membuat kerangka class dasar yang harus dilengkapi oleh subclass.");
        System.out.println("- Interface digunakan untuk menentukan perilaku (method) yang wajib dimiliki class, tanpa isi method-nya.");
    }
}
