import java.util.*;

// ---------------- ABSTRACT CLASS ----------------
abstract class Person {
    String name;
    String email;

    Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    abstract void displayInfo();
}

// ---------------- STUDENT CLASS ----------------
class Student extends Person {
    int rollNo;
    String course;
    double marks;
    String grade;

    // Constructor
    Student(int rollNo, String name, String email, String course, double marks, String grade) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        this.grade = grade;
    }

    // Overriding
    @Override
    void displayInfo() {
        System.out.println("\nStudent Info:");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }

    // Overloading
    void displayInfo(String note) {
        displayInfo();
        System.out.println("Note: " + note);
    }
}

// ---------------- INTERFACE ----------------
interface RecordActions {
    void addStudent(Student s);
    void deleteStudent(int rollNo);
    void updateStudent(int rollNo, String field, String newValue);
    Student searchStudent(int rollNo);
    void viewAllStudents();
}

// ---------------- STUDENT MANAGER ----------------
class StudentManager implements RecordActions {

    Map<Integer, Student> map = new HashMap<>();

    @Override
    public void addStudent(Student s) {
        if (map.containsKey(s.rollNo)) {
            System.out.println("❌ Duplicate Roll Number!");
            return;
        }
        map.put(s.rollNo, s);
        System.out.println("✔ Student added successfully!");
    }

    @Override
    public void deleteStudent(int rollNo) {
        if (map.remove(rollNo) != null)
            System.out.println("✔ Student deleted!");
        else
            System.out.println("❌ Student not found!");
    }

    @Override
    public void updateStudent(int rollNo, String field, String newValue) {
        Student s = map.get(rollNo);
        if (s == null) {
            System.out.println("❌ Student not found!");
            return;
        }

        switch (field.toLowerCase()) {
            case "name": s.name = newValue; break;
            case "email": s.email = newValue; break;
            case "course": s.course = newValue; break;
            case "grade": s.grade = newValue; break;
            default:
                System.out.println("❌ Invalid field!");
                return;
        }

        System.out.println("✔ Student updated!");
    }

    @Override
    public Student searchStudent(int rollNo) {
        return map.get(rollNo);
    }

    @Override
    public void viewAllStudents() {
        if (map.isEmpty()) {
            System.out.println("No records available.");
            return;
        }
        for (Student s : map.values()) {
            s.displayInfo();
        }
    }
}

// ---------------- MAIN CLASS ----------------
public class StudentManagement {
    public static void main(String[] args) {

        StudentManager sm = new StudentManager();

        Student s1 = new Student(101, "Ankit", "ankit@mail.com", "B.Tech", 85.5, "A");
        Student s2 = new Student(102, "Riya", "riya@mail.com", "M.Tech", 90.0, "A+");

        sm.addStudent(s1);
        sm.addStudent(s2);

        sm.viewAllStudents();

        System.out.println("\nOverloaded Method Output:");
        s1.displayInfo("This is overloaded version!");

        System.out.println("\nSearch roll number 102:");
        Student result = sm.searchStudent(102);
        if (result != null) result.displayInfo();

        System.out.println("\nUpdating Riya's course...");
        sm.updateStudent(102, "course", "AI & ML");

        sm.searchStudent(102).displayInfo();
    }
}