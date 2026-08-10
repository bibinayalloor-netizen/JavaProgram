// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Accept two integers, divide them, and access
//          an array element using multiple catch blocks.

import java.util.Scanner;

public class Labcycle3_Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int[] arr = {a, b};

            System.out.println("Division = " + (a / b));
            System.out.println("Third element = " + arr[2]);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is invalid");
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }
}