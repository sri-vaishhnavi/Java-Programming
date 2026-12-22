class Chocolate {
    String brand = "Cadbury";

    void displayBrand() {
        System.out.println("Brand: " + brand);
    }
}

class DairyMilk extends Chocolate {
    String name = "Dairy Milk";

    void displayName() {
        System.out.println("Chocolate: " + name);
    }
}

class Silk extends DairyMilk {
    String type = "Silk Oreo";

    void displayType() {
        System.out.println("Type: " + type);
    }
}

public class Chocolatee {
    public static void main(String[] args) {

        Silk s = new Silk();

        s.displayBrand();
        s.displayName();
        s.displayType();
    }
}
