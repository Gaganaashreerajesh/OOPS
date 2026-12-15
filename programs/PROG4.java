import java.util.Scanner;

class Account {
    private final String number, holder;
    private double balance;
    Account(String number,String holder,double opening) {
        this.number=number; this.holder=holder; balance=opening;
    }
    void deposit(double amount) {
        if (amount<=0) throw new IllegalArgumentException("Amount must be positive");
        balance+=amount;
    }
    boolean withdraw(double amount) {
        if (amount<=0 || amount>balance) return false;
        balance-=amount; return true;
    }
    void show() { System.out.printf("%s | %s | Balance: Rs. %.2f%n",number,holder,balance); }
}
public class PROG4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Account a=new Account("AC1001","Student",1000);
        a.show();
        System.out.print("Deposit amount: "); a.deposit(sc.nextDouble());
        System.out.print("Withdraw amount: ");
        if (!a.withdraw(sc.nextDouble())) System.out.println("Withdrawal declined");
        a.show(); sc.close();
    }
}
