import java.util.Scanner;

class Student {
    protected String name;
    protected int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public void calculateGrade() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

class UGStudent extends Student {

    public UGStudent(String name, int marks) {
        super(name, marks);
    }

    @Override
    public void calculateGrade() {
        String grade;

        if (marks >= 75)
            grade = "A";
        else if (marks >= 60)
            grade = "B";
        else if (marks >= 50)
            grade = "C";
        else
            grade = "Fail";

        System.out.println("Student Type: UG Student");
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}

class PGStudent extends Student {

    public PGStudent(String name, int marks) {
        super(name, marks);
    }

    @Override
    public void calculateGrade() {
        String grade;

        if (marks >= 80)
            grade = "A";
        else if (marks >= 65)
            grade = "B";
        else if (marks >= 55)
            grade = "C";
        else
            grade = "Fail";

        System.out.println("Student Type: PG Student");
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}

public class StudentResult {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student student = null;

        System.out.println("Student Result Processing App");
        System.out.println("1. UG Student");
        System.out.println("2. PG Student");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        if (choice == 1) {
            student = new UGStudent(name, marks);
        } 
        else if (choice == 2) {
            student = new PGStudent(name, marks);
        } 
        else {
            System.out.println("Invalid Choice!");
            System.exit(0);
        }

        System.out.println("\nResult");
        student.calculateGrade();   
        sc.close();
    }
}
