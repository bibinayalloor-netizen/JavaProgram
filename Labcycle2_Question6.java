// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Create multiple objects and request garbage
//          collection using System.gc().

class Student {
    Student() {
        System.out.println("Object Created");
    }

    protected void finalize() {
        System.out.println("Object Destroyed");
    }
}

public class Labcycle2_Question6 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1 = null;
        s2 = null;

        System.gc();

        System.out.println("Garbage Collection Requested");
    }
}