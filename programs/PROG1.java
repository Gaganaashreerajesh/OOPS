import java.util.Scanner;

class Student {
    private String usn, name;
    void read(Scanner sc) {
        System.out.print("USN: "); usn = sc.nextLine();
        System.out.print("Name: "); name = sc.nextLine();
    }
    void display() { System.out.println(usn + " - " + name); }
}
public class PROG1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = Integer.parseInt(sc.nextLine());
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) { students[i] = new Student(); students[i].read(sc); }
        System.out.println("\nStudent details:");
        for (Student s : students) s.display();
        sc.close();
    }
}
