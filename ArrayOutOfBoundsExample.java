public class ArrayOutOfBoundsExample {
    public static void main(String args[]) {
        try {
            int a[] = new int[5];
            a[6] = 9;
            System.out.println("this will not be executed");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds");
        } finally {
            System.out.println("this block is always executed");
        }
    }
}