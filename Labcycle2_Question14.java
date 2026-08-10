// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Calculate the factorial of a number
//          using recursion.

public class Labcycle2_Question14 {

    static int factorial(int n) {
        if (n == 0)
            return 1;

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;

        System.out.println("Factorial = " + factorial(n));
    }
}