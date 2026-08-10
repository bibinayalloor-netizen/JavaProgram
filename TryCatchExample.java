public class TryCatchExample {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;  // throws ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());

        }
        finally
        
        {  
                      System.out.println("This block is always executed.");
        }
    }
}
