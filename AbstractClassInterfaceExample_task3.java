// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Emergency Rescue Robot using Abstract Class
//          and Interfaces.

abstract class RescueRobot {

    String name;

    RescueRobot(String name) {
        this.name = name;
    }

    // Concrete method
    void display() {
        System.out.println("Robot: " + name);
    }

    // Abstract method
    abstract void mission();
}


// Interfaces
interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

interface Climbable {
    void climb();
}


// Air Robot
class AirRobot extends RescueRobot implements Flyable {

    AirRobot(String n) {
        super(n);
    }

    public void fly() {
        System.out.println("Flying");
    }

    void mission() {
        System.out.println("Air Rescue");
    }
}


// Water Robot
class WaterRobot extends RescueRobot implements Swimmable {

    WaterRobot(String n) {
        super(n);
    }

    public void swim() {
        System.out.println("Swimming");
    }

    void mission() {
        System.out.println("Water Rescue");
    }
}


// Mountain Robot
class MountainRobot extends RescueRobot implements Climbable {

    MountainRobot(String n) {
        super(n);
    }

    public void climb() {
        System.out.println("Climbing");
    }

    void mission() {
        System.out.println("Mountain Rescue");
    }
}


// Robot with multiple interfaces
class MultiRobot extends RescueRobot
        implements Flyable, Swimmable, Climbable {

    MultiRobot(String n) {
        super(n);
    }

    public void fly() {
        System.out.println("Flying");
    }

    public void swim() {
        System.out.println("Swimming");
    }

    public void climb() {
        System.out.println("Climbing");
    }

    void mission() {
        System.out.println("Multi Rescue");
    }
}


public class AbstractClassInterfaceExample_task3 {

    public static void main(String[] args) {

        // Create robots using abstract class references
        RescueRobot r1 = new AirRobot("Air Robot");
        RescueRobot r2 = new WaterRobot("Water Robot");
        RescueRobot r3 = new MountainRobot("Mountain Robot");
        RescueRobot r4 = new MultiRobot("Multi Robot");

        // Air Robot
        System.out.println("AIR ROBOT");
        r1.display();
        r1.mission();
        ((Flyable) r1).fly();

        // Water Robot
        System.out.println("\nWATER ROBOT");
        r2.display();
        r2.mission();
        ((Swimmable) r2).swim();

        // Mountain Robot
        System.out.println("\nMOUNTAIN ROBOT");
        r3.display();
        r3.mission();
        ((Climbable) r3).climb();

        // Multi-purpose Robot
        System.out.println("\nMULTI ROBOT");
        r4.display();
        r4.mission();

        // Demonstrate multiple interface features
        ((Flyable) r4).fly();
        ((Swimmable) r4).swim();
        ((Climbable) r4).climb();
    }
}