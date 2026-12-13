import java.util.ArrayList;
import java.util.List;

public class StudentManagement {
    private static class Student {
        private final int id;
        private final String name;
        private final double marks;

        Student(int id, String name, double marks) {
            if (id <= 0) throw new IllegalArgumentException("ID must be positive");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
            if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be between 0 and 100");
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | " + marks;
        }
    }

    private final List<Student> students = new ArrayList<>();

    public void addStudent(int id, String name, double marks) {
        if (findStudent(id) != null) throw new IllegalArgumentException("Student ID already exists");
        students.add(new Student(id, name, marks));
    }

    public Student findStudent(int id) {
        for (Student student : students) if (student.id == id) return student;
        return null;
    }

    public void printAll() {
        if (students.isEmpty()) {
            System.out.println("No students recorded.");
            return;
        }
        students.forEach(System.out::println);
    }

    public double averageMarks() {
        if (students.isEmpty()) return 0;
        double total = 0;
        for (Student student : students) total += student.marks;
        return total / students.size();
    }

    public static void main(String[] args) {
        StudentManagement manager = new StudentManagement();
        manager.addStudent(101, "Aarav", 86.5);
        manager.addStudent(102, "Meera", 91.0);
        manager.printAll();
        System.out.printf("Average marks: %.2f%n", manager.averageMarks());
    }
}
