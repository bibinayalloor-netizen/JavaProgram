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

// Abstract Class
abstract class RescueRobot {

    int id;
    String name;

    // Constructor
    RescueRobot(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Normal Method
    void display() {
        System.out.println("Robot ID : " + id);
        System.out.println("Robot Name : " + name);
    }

    // Abstract Method
    abstract void mission();
}

// Drone Robot
class DroneRobot extends RescueRobot implements Flyable {

    DroneRobot(int id, String name) {
        super(id, name);
    }

    public void fly() {
        System.out.println("Drone is flying.");
    }

    void mission() {
        System.out.println("Mission: Find victims from the sky.");
    }
}

// Water Robot
class WaterRobot extends RescueRobot implements Swimmable {

    WaterRobot(int id, String name) {
        super(id, name);
    }

    public void swim() {
        System.out.println("Robot is swimming.");
    }

    void mission() {
        System.out.println("Mission: Rescue people in water.");
    }
}

// Mountain Robot
class MountainRobot extends RescueRobot implements Climbable {

    MountainRobot(int id, String name) {
        super(id, name);
    }

    public void climb() {
        System.out.println("Robot is climbing.");
    }

    void mission() {
        System.out.println("Mission: Rescue people on mountains.");
    }
}

// Main Class
public class EmergencyRescueRobotSystem1 {

    public static void main(String[] args) {

        // Create objects
        DroneRobot d = new DroneRobot(101, "Sky Robot");
        WaterRobot w = new WaterRobot(102, "Water Robot");
        MountainRobot m = new MountainRobot(103, "Mountain Robot");

        // Drone Robot
        System.out.println("----- Drone Robot -----");
        d.display();
        d.mission();
        d.fly();

        // Water Robot
        System.out.println("\n----- Water Robot -----");
        w.display();
        w.mission();
        w.swim();

        // Mountain Robot
        System.out.println("\n----- Mountain Robot -----");
        m.display();
        m.mission();
        m.climb();
    }
}