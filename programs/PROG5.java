class Person {
    protected String name;
    Person(String name) { this.name=name; }
    void introduce() { System.out.println("Name: "+name); }
}
class Student extends Person {
    private final String course;
    Student(String name,String course) { super(name); this.course=course; }
    @Override void introduce() { super.introduce(); System.out.println("Course: "+course); }
}
public class PROG5 {
    public static void main(String[] args) {
        Person p=new Student("Ananya","Computer Science");
        p.introduce();
    }
}
