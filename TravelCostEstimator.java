import java.util.Scanner;

public class TravelCostEstimator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the distance to be traveled (in kilometers): ");
        double distance = sc.nextDouble();

        System.out.print("Enter the fuel efficiency of the vehicle (in km/l): ");
        double fuelEfficiency = sc.nextDouble();

        System.out.print("Enter the cost of fuel per liter: ");
        double fuelCostPerLiter = sc.nextDouble();

        double fuelNeeded = distance / fuelEfficiency;
        double totalFuelCost = fuelNeeded * fuelCostPerLiter;   

        System.out.println("Estimated travel cost: Rs:" + totalFuelCost);
    }


}
