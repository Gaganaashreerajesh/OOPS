class Box<T> {
    private T value;
    void set(T value) { this.value=value; }
    T get() { return value; }
}
public class PROG10B {
    public static void main(String[] args) {
        Box<Integer> integerBox=new Box<>();
        integerBox.set(100);
        Box<String> stringBox=new Box<>();
        stringBox.set("Object-oriented Java");
        System.out.println("Integer box: "+integerBox.get());
        System.out.println("String box: "+stringBox.get());
    }
}
