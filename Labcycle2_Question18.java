// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Demonstrate a static variable that counts
//          the total number of objects created.

public class Labcycle2_Question18 {

    // Make Student an inner static class to avoid top-level name conflicts
    static class Student {
        static int count = 0;

        Student() {
            count++;
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        System.out.println("Objects Created : " + Student.count);
    }
}