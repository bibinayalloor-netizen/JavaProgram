// Superclass
class Animal {

    String name;

    // Parent class constructor
    Animal(String name) {
        this.name = name;
    }
}

// Child class
class Dog extends Animal {

    // Child class constructor
    Dog(String name) {
        super(name);   // Calls the parent constructor
    }

    // Display method
    void display() {
        System.out.println(name);
    }
}

// Main class
public class Testo {

    public static void main(String[] args) {

        // Create Dog object
        Dog d = new Dog("Tommy");

        // Display the dog's name
        d.display();
    }
}