import java.util.Scanner;
import java.util.InputMismatchException;
public class InputMismatchExample {
     public static void main(String args[]){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter an integer: ");
            int num = sc.nextInt();
            System.out.println("You entered: " + num);
        } catch (InputMismatchException e) {
            System.out.println("Input Mismatch Exception: " + e.getMessage());
        }
     }
 }