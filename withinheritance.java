class withinheritance {
    String collegeName = "NGP College";

    void displayCollege() {
        System.out.println(collegeName);
    }
}

class Student extends College {
}

class Teacher extends College {
}

public class collage {
    public static void main(String[] args) {

        Student s = new Student();
        Teacher t = new Teacher();

        s.displayCollege();
        t.displayCollege();
    }
}