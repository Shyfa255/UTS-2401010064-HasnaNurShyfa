//Soal 4 - Inheritance & Polymorphism
class Person {
    public void introduce() {
        System.out.println("Saya adalah manusia.");
    }
}

class Student extends Person {
    @Override
    public void introduce() {
        System.out.println("Saya adalah mahasiswa.");
    }
}

class Lecturer extends Person {
    @Override
    public void introduce() {
        System.out.println("Saya adalah dosen.");
    }
}

public class Soal4 {
    public static void main(String[] args) {
        Person[] people = { new Student(), new Lecturer(), new Person() };
        for (Person p : people) {
            p.introduce(); // Polymorphism
        }
    }
}
// Penjelasan:
// Inheritance artinya pewarisan. Class Student dan Lecturer mewarisi class Person.
// Polymorphism artinya satu method bisa punya perilaku berbeda tergantung objeknya.
// Contohnya, method introduce() menampilkan pesan berbeda untuk Student dan Lecturer.