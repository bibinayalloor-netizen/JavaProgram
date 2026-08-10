// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Create an Employee class with a parameterized
//          constructor to initialize name and salary.

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee Name : " + name);
        System.out.println("Employee Salary : " + salary);
    }
}

public class Labcycle2_Question2 {
    public static void main(String[] args) {
        Employee e = new Employee("Rahul", 35000);
        e.display();
    }
}