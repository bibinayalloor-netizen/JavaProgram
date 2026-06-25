import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter birth year: ");
        int byear = sc.nextInt();

        System.out.print("Enter birth month: ");
        int bmonth = sc.nextInt();

        System.out.print("Enter birth day: ");
        int bday = sc.nextInt();

        System.out.print("Enter current year: ");
        int cyear = sc.nextInt();

        System.out.print("Enter current month: ");
        int cmonth = sc.nextInt();

        System.out.print("Enter current day: ");
        int cday = sc.nextInt();

        int age = cyear - byear;

        if (cmonth < bmonth || (cmonth == bmonth && cday < bday)) {
            age--;
        }

        System.out.println("Age = " + age);

        sc.close();
    }
}