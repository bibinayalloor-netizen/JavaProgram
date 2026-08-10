// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Demonstrate a static method to convert
//          temperature from Celsius to Fahrenheit.

class Temperature {

    static double convert(double celsius) {
        return (celsius * 9 / 5) + 32;
    }
}

public class Labcycle2_Question19 {

    public static void main(String[] args) {
        double celsius = 30;

        System.out.println("Fahrenheit = " + Temperature.convert(celsius));
    }
}