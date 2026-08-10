class Student
{
    String name;
    int age;


    Student(String n, int a)
    {
        name = n;
        age = a;
    }
}


class Demo
{
    public static void main(String args[])
    {

        Student s1 = new Student("Anu",20);
        Student s2 = new Student("Binu",22);


        System.out.println(s1.name);
        System.out.println(s2.name);
    }
}
