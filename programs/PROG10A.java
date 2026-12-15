import java.util.ArrayList;
import java.util.Collections;

public class PROG10A {
    public static void main(String[] args) {
        ArrayList<String> names=new ArrayList<>();
        names.add("Ravi"); names.add("Ananya"); names.add("Meera");
        System.out.println("Original list: "+names);
        Collections.sort(names);
        System.out.println("Sorted list: "+names);
        names.remove("Ravi");
        System.out.println("After removal: "+names);
        System.out.println("Contains Meera? "+names.contains("Meera"));
    }
}
