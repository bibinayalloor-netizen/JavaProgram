// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Perform division using try-catch and display
//          a message using the finally block.

import java.util.Scanner;

public class Labcycle3_Question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter two numbers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();

            System.out.println("Result = " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } finally {
            System.out.println("Program completed");
        }
    }
}