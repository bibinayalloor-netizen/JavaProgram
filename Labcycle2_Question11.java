// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Pass two Box objects to a method and
//          display the box having larger volume.

class Box {
    int length, breadth, height;

    Box(int l, int b, int h) {
        length = l;
        breadth = b;
        height = h;
    }

    int volume() {
        return length * breadth * height;
    }
}

public class Labcycle2_Question11 {

    static void larger(Box b1, Box b2) {
        if (b1.volume() > b2.volume())
            System.out.println("Larger Box Volume = " + b1.volume());
        else
            System.out.println("Larger Box Volume = " + b2.volume());
    }

    public static void main(String[] args) {
        Box b1 = new Box(3, 4, 5);
        Box b2 = new Box(5, 4, 6);

        larger(b1, b2);
    }
}