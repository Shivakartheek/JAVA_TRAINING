class Shape {
    void calculateArea() {
        System.out.println("Calculating Area");
    }
}
class Circle extends Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
    }
}
class Rectangle extends Shape {
    double length, breadth;
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}
class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}
public class ShapeAreaCalculator {
    public static void main(String[] args) {
        Shape s = new Circle(7);
        s.calculateArea();
        Shape s2 = new Rectangle(10, 5);
        s2.calculateArea();
        Shape s3 = new Triangle(8, 6);
        s3.calculateArea();
    }
}
