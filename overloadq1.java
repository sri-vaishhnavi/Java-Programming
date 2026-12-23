class Student {
    double mark(double m1, double m2, double m3, double m4, double m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    double mark(double total) {
        return total / 5;
    }
}

public class overloadq1 {
    public static void main(String[] args) {
        Student s = new Student();
        double total = s.mark(70, 80, 90, 88, 97);

        System.out.println("total :" + total);
        System.out.println("Average :" + s.mark(total));
    }
}