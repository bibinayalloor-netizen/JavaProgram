// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Demonstrate the final keyword by declaring
//          PI as a constant and calculating circle area.

public class Labcycle2_Question20 {

    public static void main(String[] args) {
        final double PI = 3.14159;

        double radius = 5;

        double area = PI * radius * radius;

        System.out.printf("Area = %.2f", area);
    }
}