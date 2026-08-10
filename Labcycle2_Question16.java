// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Find the nth Fibonacci number using recursion.

public class Labcycle2_Question16 {

    static int fibonacci(int n) {
        if (n <= 1)
            return n;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int n = 7;

        System.out.println("Fibonacci Number = " + fibonacci(n));
    }
}