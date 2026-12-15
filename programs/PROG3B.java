interface Payable { double calculatePay(); }
class FullTimeEmployee implements Payable {
    private final double monthlySalary;
    FullTimeEmployee(double salary) { monthlySalary=salary; }
    public double calculatePay() { return monthlySalary; }
}
class ContractEmployee implements Payable {
    private final int hours; private final double rate;
    ContractEmployee(int hours,double rate) { this.hours=hours; this.rate=rate; }
    public double calculatePay() { return hours*rate; }
}
public class PROG3B {
    public static void main(String[] args) {
        Payable[] people = { new FullTimeEmployee(42000), new ContractEmployee(80,500) };
        for (Payable p : people) System.out.printf("Payment: Rs. %.2f%n",p.calculatePay());
    }
}
