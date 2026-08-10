// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Create a method that returns a Student object
//          containing name and mark.

class Student {
    String name;
    int mark;

    Student(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }
}

public class Labcycle2_Question12 {

    static Student getStudent() {
        return new Student("Arun", 87);
    }

    public static void main(String[] args) {
        Student s = getStudent();

        System.out.println("Student Name : " + s.name);
        System.out.println("Student Mark : " + s.mark);
    }
}