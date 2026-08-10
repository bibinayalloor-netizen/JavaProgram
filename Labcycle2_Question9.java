// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Overload the area() method to calculate
//          the area of a square and rectangle.

class Area {
    int area(int side) {
        return side * side;
    }

    int area(int length, int breadth) {
        return length * breadth;
    }
}

public class Labcycle2_Question9 {
    public static void main(String[] args) {
        Area a = new Area();

        System.out.println("Area of Square = " + a.area(6));
        System.out.println("Area of Rectangle = " + a.area(8, 4));
    }
}