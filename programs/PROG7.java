class Shape {
    double area() { return 0; }
}
class Circle extends Shape {
    private final double radius;
    Circle(double radius) { this.radius=radius; }
    @Override double area() { return Math.PI*radius*radius; }
}
class Rectangle extends Shape {
    private final double length,width;
    Rectangle(double length,double width) { this.length=length; this.width=width; }
    @Override double area() { return length*width; }
}
public class PROG7 {
    public static void main(String[] args) {
        Shape[] shapes={new Circle(3),new Rectangle(4,5)};
        for (Shape s:shapes) System.out.printf("%s area = %.2f%n",s.getClass().getSimpleName(),s.area());
    }
}
