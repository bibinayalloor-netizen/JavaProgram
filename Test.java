// Superclass
class Animal {
        String name = "Animal";

   
}

// Subclass
class Dog extends Animal {

     String name = "Dog";

    void display() {

        System.out.println(name);

        System.out.println(super.name);

    }
}

// Main class
public class Test {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.display();
    }
}