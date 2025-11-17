
    import java.util.*;
class Person {
    protected int id;
    protected String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

class Student extends Person {
    private String course;
    private double marks;

    Student(int id, String name, String course, double marks) {
        super(id, name);
        this.course = course;
        this.marks = marks;
    }

    public String getCourse() { return course; }
    public double getMarks() { return marks; }

    public void setMarks(double marks) { this.marks = marks; }


    @Override
    public void display() {
        super.display();
        System.out.println("Course: " + course + ", Marks: " + marks);
    }
}

public class StudentManagement {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateMarks(); break;
                case 4: deleteStudent(); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(id, name, course, marks));
        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        for (Student s : students) {
            s.display();
            System.out.println("---------------------");
        }
    }

    static void updateMarks() {
        System.out.print("Enter Student ID to update marks: ");
        int id = sc.nextInt();
        for (Student s : students) {
            if (s.id == id) {
                System.out.print("Enter new marks: ");
                double newMarks = sc.nextDouble();
                s.setMarks(newMarks);
                System.out.println("Marks Updated Successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        Iterator<Student> itr = students.iterator();
        while (itr.hasNext()) {
            if (itr.next().id == id) {
                itr.remove();
                System.out.println("Student Deleted Successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }
}

