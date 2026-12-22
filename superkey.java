  class fruits {
    String name = "mango";
}

class child extends fruits {
    String name = "apple juice";

    void display() {
        System.out.println(name);
        System.out.println(super.name);
    }
}

public class superkey {
    public static void main(String[] args) {
        child c = new child();
        c.display();
    }
}