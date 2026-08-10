// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Accept an integer and handle non-integer input
//          using InputMismatchException.

import java.util.Scanner;
import java.util.InputMismatchException;

public class Labcycle3_Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int n = sc.nextInt();

            System.out.println("You entered: " + n);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter an integer.");
        }
    }
}