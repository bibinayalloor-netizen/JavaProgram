import java.util.Scanner;

public class Java_Lab_Cycle1_Question17 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Calculator Menu");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter first number: ");
        int A = sc.nextInt();

        System.out.print("Enter second number: ");
        int B = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Result = " + (A + B));
                break;

            case 2:
                System.out.println("Result = " + (A - B));
                break;

            case 3:
                System.out.println("Result = " + (A * B));
                break;

            case 4:
                if (B != 0) {
                    System.out.println("Result = " + (A / B));
                } else {
                    System.out.println("Division by zero is not possible.");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}