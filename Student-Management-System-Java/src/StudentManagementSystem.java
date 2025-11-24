import java.util.*;

// same as earlier
class Student {
    private int id;
    private String name;
    private String course;
    private double marks;

    public Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public int getId() { return id; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Course: " + course + " | Marks: " + marks;
    }
}

public class StudentManagementSystem {

    private static final Scanner sc = new Scanner(System.in);
    private static final Map<Integer, Student> studentMap = new HashMap<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateMarks();
                case 4 -> deleteStudent();
                case 5 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        studentMap.put(id, new Student(id, name, course, marks));
        System.out.println("✔ Student added successfully!");
    }

    private static void viewStudents() {
        if (studentMap.isEmpty()) { System.out.println("No students found!"); return; }
        System.out.println("\n---- Student List ----");
        studentMap.values().forEach(System.out::println);
    }

    private static void updateMarks() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        if (!studentMap.containsKey(id)) { System.out.println("Student not found!"); return; }
        System.out.print("Enter new Marks: ");
        studentMap.get(id).setMarks(sc.nextDouble());
        System.out.println("✔ Updated successfully!");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        System.out.println(studentMap.remove(id) != null ? "✔ Deleted successfully!" : "Student not found!");
    }
}
