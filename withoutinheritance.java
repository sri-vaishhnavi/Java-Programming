class Student {
    String collegeName = "NGP College";

    void displayCollege() {
        System.out.println(collegeName);
    }
}

class Teacher {
    String collegeName = "NGP College";

    void displayCollege() {
        System.out.println(collegeName);
    }
}

public class collage {
    public static void main(String[] args) {

        Student s = new Student();
        Teacher t = new Teacher();

        s.displayCollege();
        t.displayCollege();
    }
}