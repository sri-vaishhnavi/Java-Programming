class Student {
    String name = "ABC";

    void display() {
        System.out.println(name);
    }

    void show(Studen s) {
        s.display();
    }

    void callDisplay() {
        show(this);
    }
}

public class Student2 {
    public static void main(String[] args) {
        Studen s1 = new Studen();
        s1.callDisplay();
    }
}