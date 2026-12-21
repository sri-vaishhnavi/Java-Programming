public class keyword {
    String name;
    int age;

    // parametraized constructor
    keyword(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Student name:" + name);
        System.out.println("Student age:" + age);
    }

    public static void main(String[] args) {
        parametraized s1 = new parametraized("ABC", 21);
        parametraized s2 = new parametraized("XYZ", 20);

        s1.display();
        s2.display();
    }
}







