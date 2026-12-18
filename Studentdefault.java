class Studentdefault {
    String name;
    int age;

    // Default constructor
    Student() {
    }

    void display() {
        System.out.println("Student name: " + name);
        System.out.println("Student age: " + age);
    }
}


    public static void main(String[] args) {

        Student s1 = new Student();

        s1.display();
    }
}
