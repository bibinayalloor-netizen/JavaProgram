// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Return a Circle object after calculating
//          its area and display radius and area.

class Circle {
    double radius;
    double area;

    Circle(double radius) {
        this.radius = radius;
        area = Math.PI * radius * radius;
    }
}

public class Labcycle2_Question13 {

    static Circle calculate() {
        return new Circle(7);
    }

    public static void main(String[] args) {
        Circle c = calculate();

        System.out.println("Radius = " + c.radius);
        System.out.printf("Area = %.2f", c.area);
    }
}