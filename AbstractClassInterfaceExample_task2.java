// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Smart Device Control System using Interfaces
//          and Multiple Inheritance.

interface WiFi {
    void wifi();
}

interface Voice {
    void voice();
}

interface Music {
    void music();
}

interface Video {
    void video();
}

interface Temperature {
    void temp();
}


// Smart Speaker
class Speaker implements WiFi, Voice, Music {

    public void wifi() {
        System.out.println("WiFi Connected");
    }

    public void voice() {
        System.out.println("Voice Control ON");
    }

    public void music() {
        System.out.println("Playing Music");
    }
}


// Smart TV
class TV implements WiFi, Music, Video {

    public void wifi() {
        System.out.println("WiFi Connected");
    }

    public void music() {
        System.out.println("Playing Music");
    }

    public void video() {
        System.out.println("Streaming Video");
    }
}


// Smart AC
class AC implements WiFi, Voice, Temperature {

    public void wifi() {
        System.out.println("WiFi Connected");
    }

    public void voice() {
        System.out.println("Voice Control ON");
    }

    public void temp() {
        System.out.println("Temperature: 24 C");
    }
}


// Smart Car - Multiple Interfaces
class SmartCar implements WiFi, Voice, Music, Video {

    public void wifi() {
        System.out.println("WiFi Connected");
    }

    public void voice() {
        System.out.println("Voice Control ON");
    }

    public void music() {
        System.out.println("Playing Music");
    }

    public void video() {
        System.out.println("Streaming Video");
    }
}


public class AbstractClassInterfaceExample_task2 {

    public static void main(String[] args) {

        // Create device objects
        Speaker s = new Speaker();
        TV t = new TV();
        AC a = new AC();
        SmartCar c = new SmartCar();

        // Demonstrate Speaker features
        System.out.println("SPEAKER");
        s.wifi();
        s.voice();
        s.music();

        // Demonstrate TV features
        System.out.println("\nTV");
        t.wifi();
        t.music();
        t.video();

        // Demonstrate AC features
        System.out.println("\nAC");
        a.wifi();
        a.voice();
        a.temp();

        // Demonstrate Smart Car features
        System.out.println("\nSMART CAR");
        c.wifi();
        c.voice();
        c.music();
        c.video();
    }
}