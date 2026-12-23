class calc {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(int a, double b) {
        return a + b;
    }

    double add(double b, int a) {
        return b + a;
    }
}

public class overloading {
    public static void main(String[] args) {
        calc d = new calc();

        System.out.println(d.add(10, 20));
        System.out.println(d.add(30, 40, 50));
        System.out.println(d.add(10.12, 20.56));
        System.out.println(d.add(10, 20.33));
        System.out.println(d.add(10.11, 20));
    }
}