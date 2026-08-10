// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Accept an array index and display the element.
//          Handle invalid array index.

import java.util.Scanner;

public class Labcycle3_Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = {10, 20, 30, 40, 50};

        try {
            System.out.print("Enter index: ");
            int index = sc.nextInt();

            System.out.println("Element = " + a[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }
    }
}