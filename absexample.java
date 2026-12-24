abstract class vehicle {
    String brand;

    void start() {
        System.out.println("vehicle started");
    }

    abstract void fueltype();
}

class car extends vehicle {
    void fueltype() {
        System.out.println("car moving");
    }
}

class bike extends vehicle {
    void fueltype() {
        System.out.println("bike starting");
    }
}

public class absexample {
    public static void main(String[] args) {
        car c = new car();
        bike b = new bike();
    
        c.fueltype();
        b.fueltype();
    }
}