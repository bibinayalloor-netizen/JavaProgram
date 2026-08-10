// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Accept two integers and perform division.
//          Handle division by zero using try-catch.

import java.util.Scanner;

public class Labcycle3_Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter numerator: ");
            int a = sc.nextInt();

            System.out.print("Enter denominator: ");
            int b = sc.nextInt();

            System.out.println("Result = " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}