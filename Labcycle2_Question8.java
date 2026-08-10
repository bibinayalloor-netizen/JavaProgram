// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Overload the display() method to print
//          an integer, double, and string.

class Display {
    void display(int n) {
        System.out.println("Integer : " + n);
    }

    void display(double n) {
        System.out.println("Double : " + n);
    }

    void display(String s) {
        System.out.println("String : " + s);
    }
}

public class Labcycle2_Question8 {
    public static void main(String[] args) {
        Display d = new Display();

        d.display(10);
        d.display(25.6);
        d.display("Java");
    }
}