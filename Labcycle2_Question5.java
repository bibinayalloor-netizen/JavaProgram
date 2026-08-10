// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Use this() to invoke multiple constructors.

class Student {
    String name;
    int age;

    Student() {
        System.out.println("Default Constructor");
    }

    Student(String name, int age) {
        this();
        this.name = name;
        this.age = age;

        System.out.println("Parameterized Constructor");
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}

public class Labcycle2_Question5 {
    public static void main(String[] args) {
        Student s = new Student("Manu", 21);
    }
}