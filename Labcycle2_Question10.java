// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Pass a Student object to a method and
//          display the student details.

class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

public class Labcycle2_Question10 {

    static void display(Student s) {
        System.out.println("Student Name : " + s.name);
        System.out.println("Roll No : " + s.rollNo);
    }

    public static void main(String[] args) {
        Student s = new Student("Neha", 25);

        display(s);
    }
}