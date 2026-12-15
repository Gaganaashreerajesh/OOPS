import java.util.Scanner;

public class PROG1 {
    static void showStudentDetails() {
        System.out.println("================================");
        System.out.println("Student : Gaganaa Shree Rajesh");
        System.out.println("USN     : 1WA25CS086");
        System.out.println("GitHub  : https://github.com/Gaganaashreerajesh/OOPS");
        System.out.println("================================");
    }
    static class Student {
        private String usn, name;
        void read(Scanner sc) {
            System.out.print("Enter student USN: "); usn = sc.nextLine();
            System.out.print("Enter student name: "); name = sc.nextLine();
        }
        void display() { System.out.println("USN: " + usn + " | Student: " + name); }
    }
    public static void main(String[] args) {
        showStudentDetails();
        Scanner sc = new Scanner(System.in);
        System.out.print("How many student records? ");
        int n = Integer.parseInt(sc.nextLine());
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) { students[i] = new Student(); students[i].read(sc); }
        System.out.println("\n--- Student Record List ---");
        for (Student s : students) s.display();
        sc.close();
    }
}
