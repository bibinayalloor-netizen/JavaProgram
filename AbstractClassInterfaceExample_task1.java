// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: University Evaluation System using Abstract Class
//          and Abstract Methods.

abstract class StudentEvaluation {
    String name;
    int rollNo;

    StudentEvaluation(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Concrete method
    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo);
    }

    // Abstract methods
    abstract int total();
    abstract void grade();
}

class UG extends StudentEvaluation {
    int a, b, c;

    UG(String n, int r, int a, int b, int c) {
        super(n, r);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    int total() {
        return a + b + c;
    }

    void grade() {
        System.out.println("Grade: " + (total() >= 240 ? "A" : "B"));
    }
}

class PG extends StudentEvaluation {
    int a, b, c;

    PG(String n, int r, int a, int b, int c) {
        super(n, r);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    int total() {
        return a + b + c;
    }

    void grade() {
        System.out.println("Grade: " + (total() >= 270 ? "A" : "B"));
    }
}

class Certificate extends StudentEvaluation {
    int a, b;

    Certificate(String n, int r, int a, int b) {
        super(n, r);
        this.a = a;
        this.b = b;
    }

    int total() {
        return a + b;
    }

    void grade() {
        System.out.println("Grade: " + (total() >= 160 ? "A" : "B"));
    }
}

public class AbstractClassInterfaceExample_task1 {

    public static void main(String[] args) {

        // Create multiple objects using abstract class reference
        StudentEvaluation[] s = {
            new UG("Arun", 101, 80, 85, 90),
            new UG("Anu", 102, 70, 75, 80),
            new PG("Rahul", 103, 90, 95, 92),
            new Certificate("Maya", 104, 85, 80),
            new UG("Neha", 105, 88, 82, 90)
        };

        // Display details, total and grade
        for (StudentEvaluation x : s) {
            x.display();
            System.out.println("Total: " + x.total());
            x.grade();
            System.out.println();
        }
    }
}