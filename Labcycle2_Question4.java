// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Demonstrate the use of this keyword to
//          distinguish local and instance variables.

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Student Name : " + name);
        System.out.println("Age : " + age);
    }
}

public class Labcycle2_Question4 {
    public static void main(String[] args) {
        Student s = new Student("Anu", 20);
        s.display();
    }
}