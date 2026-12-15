class NumberPrinter extends Thread {
    private final int start;
    NumberPrinter(int start) { this.start=start; }
    public void run() {
        for (int i=start;i<start+5;i++) {
            System.out.println(getName()+": "+i);
            try { Thread.sleep(100); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
        }
    }
}
public class PROG8 {
    public static void main(String[] args) throws InterruptedException {
        Thread first=new NumberPrinter(1), second=new NumberPrinter(6);
        first.setName("Thread-A"); second.setName("Thread-B");
        first.start(); second.start();
        first.join(); second.join();
        System.out.println("Both threads completed.");
    }
}
