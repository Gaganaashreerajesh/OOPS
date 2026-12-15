import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) { super(message); }
}
public class PROG6 {
    static void validateAge(int age) throws InvalidAgeException {
        if (age<18) throw new InvalidAgeException("Age must be at least 18");
        System.out.println("Eligible");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter age: ");
        try { validateAge(sc.nextInt()); }
        catch (InvalidAgeException e) { System.out.println("Error: "+e.getMessage()); }
        catch (java.util.InputMismatchException e) { System.out.println("Enter a valid integer"); }
        finally { sc.close(); }
    }
}
