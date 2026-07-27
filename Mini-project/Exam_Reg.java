import java.util.Scanner;

// Student Class
class Student {

    // Encapsulation
    private int studentId;
    private String studentName;
    private String department;

    // Constructor
    Student(int studentId, String studentName, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }
}


// Parent Class
class Exam {

    protected String examName;

    // Constructor
    Exam(String examName) {
        this.examName = examName;
    }

    // Method
    public double calculateFee() {
        return 0;
    }

    // Display exam details
    public void displayExamDetails() {
        System.out.println("Exam Name: " + examName);
    }
}


// Child Class 1
class RegularExam extends Exam {

    // Constructor
    RegularExam(String examName) {
        super(examName);
    }

    // Method Overriding
    @Override
    public double calculateFee() {
        return 500;
    }
}


// Child Class 2
class SupplementaryExam extends Exam {

    // Constructor
    SupplementaryExam(String examName) {
        super(examName);
    }

    // Method Overriding
    @Override
    public double calculateFee() {
        return 750;
    }
}


// Main Class
public class Exam_Reg{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student Input
        System.out.println("===== EXAM REGISTRATION SYSTEM =====");

        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        // Create Student Object
        Student student = new Student(
                studentId,
                studentName,
                department
        );

        // Exam Selection
        System.out.println("\nSelect Exam Type:");
        System.out.println("1. Regular Exam");
        System.out.println("2. Supplementary Exam");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        Exam exam;

        // Polymorphism
        if (choice == 1) {
            exam = new RegularExam("Semester Examination");
        } 
        else if (choice == 2) {
            exam = new SupplementaryExam("Supplementary Examination");
        } 
        else {
            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }

        // Display Registration Details
        System.out.println("\n===== REGISTRATION DETAILS =====");

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getStudentName());
        System.out.println("Department: " + student.getDepartment());

        exam.displayExamDetails();

        System.out.println("Exam Fee: $" + exam.calculateFee());

        System.out.println("\nExam Registration Successful!");

        sc.close();
    }
}