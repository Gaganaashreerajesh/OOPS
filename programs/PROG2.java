import java.util.Scanner;

class Book {
    int id; String title, author; double price;
    static int count;
    Book(int id, String title, String author, double price) {
        this.id=id; this.title=title; this.author=author; this.price=price; count++;
    }
    boolean search(int id) { return this.id == id; }
    boolean search(String title) { return this.title.equalsIgnoreCase(title); }
    void display() { System.out.printf("%d | %s | %s | Rs. %.2f%n", id,title,author,price); }
}
public class PROG2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book[] books = { new Book(1,"Java","Herbert Schildt",550),
                         new Book(2,"Effective Java","Joshua Bloch",750) };
        for (Book b : books) b.display();
        System.out.println("Books created: " + Book.count);
        System.out.print("Search by ID: "); int id=sc.nextInt(); sc.nextLine();
        boolean found=false;
        for (Book b : books) if (b.search(id)) { b.display(); found=true; }
        if (!found) System.out.println("Book not found");
        System.out.print("Search by title: "); String title=sc.nextLine();
        found=false;
        for (Book b : books) if (b.search(title)) { b.display(); found=true; }
        if (!found) System.out.println("Book not found");
        Book costly = books[0].price >= books[1].price ? books[0] : books[1];
        System.out.print("Costlier book: "); costly.display();
        sc.close();
    }
}
