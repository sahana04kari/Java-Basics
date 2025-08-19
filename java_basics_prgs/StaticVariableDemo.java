class Student {
    static String college = "XYZ University";
    String name;

    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Student Name: " + name + ", College: " + college);
    }
}

public class StaticVariableDemo {
    public static void main(String[] args) {
        Student student1 = new Student("Alice");
        Student student2 = new Student("Bob");
        student1.display();
        student2.display();
    }
}


