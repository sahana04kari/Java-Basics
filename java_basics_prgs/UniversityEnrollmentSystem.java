class Student {
    String name;
    static int idCounter = 0;
    int id;

    Student(String name) {
        this.name = name;
        this.id = ++idCounter; // Auto-generate unique ID
    }

    void display() {
        System.out.println("Student ID: " + id + ", Name: " + name);
    }
}

public class UniversityEnrollmentSystem {
    public static void main(String[] args) {
        Student student1 = new Student("Alice");
        Student student2 = new Student("Bob");
        student1.display();
        student2.display();
    }
}
