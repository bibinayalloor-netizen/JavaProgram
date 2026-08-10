// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Demonstrate the finalize() method by making
//          an object eligible for garbage collection.

class Test {
    Test() {
        System.out.println("Object Created");
    }

    protected void finalize() {
        System.out.println("finalize() method called");
    }
}

public class Labcycle2_Question7 {
    public static void main(String[] args) {
        Test t = new Test();

        t = null;

        System.gc();
    }
}