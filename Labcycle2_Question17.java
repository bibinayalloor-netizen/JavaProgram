// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Demonstrate access control using private
//          data members with getter and setter methods.

class Student {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

public class Labcycle2_Question17 {

    public static void main(String[] args) {
        Student s = new Student();

        s.setName("Maya");
        s.setAge(19);

        System.out.println("Student Name : " + s.getName());
        System.out.println("Age : " + s.getAge());
    }
}