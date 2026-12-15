import java.util.Scanner;

public class PROG2 {
    static void showStudentDetails() {
        System.out.println("Student: Gaganaa Shree Rajesh | USN: 1WA25CS086");
        System.out.println("GitHub: https://github.com/Gaganaashreerajesh/OOPS");
        System.out.println("----------------------------------------");
    }
    static class Book {
        int id; String title, author; double price;
        static int count;
        Book(int id, String title, String author, double price) {
            this.id=id; this.title=title; this.author=author; this.price=price; count++;
        }
        boolean search(int id) { return this.id == id; }
        boolean search(String title) { return this.title.equalsIgnoreCase(title); }
        void display() { System.out.printf("%d | %s | %s | Rs. %.2f%n", id,title,author,price); }
    }
    public static void main(String[] args) {
        showStudentDetails();
        Scanner sc = new Scanner(System.in);
        Book[] books = { new Book(101,"Java Fundamentals","R. Nageswara Rao",625),
                         new Book(102,"Effective Java","Joshua Bloch",820) };
        System.out.println("Available books:");
        for (Book b : books) b.display();
        System.out.println("Total book objects: " + Book.count);
        System.out.print("Enter book ID to find: "); int id=sc.nextInt(); sc.nextLine();
        boolean found=false;
        for (Book b : books) if (b.search(id)) { b.display(); found=true; }
        if (!found) System.out.println("No matching book ID.");
        System.out.print("Enter title to search: "); String title=sc.nextLine();
        found=false;
        for (Book b : books) if (b.search(title)) { b.display(); found=true; }
        if (!found) System.out.println("No matching title.");
        Book costly = books[0].price >= books[1].price ? books[0] : books[1];
        System.out.print("Highest priced book: "); costly.display();
        sc.close();
    }
}
