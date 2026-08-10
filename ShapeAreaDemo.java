// Parent class (base class)
class Shape {
    // Common method - can be overridden
    public double getArea() {
        return 0.0;
    }
}

// Child class 1: Rectangle
class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }
}

// Child class 2: Circle
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

// Main class to test
public class ShapeAreaDemo {
    public static void main(String[] args) {
        // Create objects
        Rectangle rect = new Rectangle(5, 10);
        Circle circle = new Circle(7);

        // Calculate and display areas
        System.out.println("Rectangle area: " + rect.getArea());  // 50.0
        System.out.println("Circle area: " + circle.getArea());   // 153.94

        // Polymorphism: treat both as Shape
        Shape[] shapes = {rect, circle};
        for (Shape s : shapes) {
            System.out.println("Area: " + s.getArea());
        }
    }
}