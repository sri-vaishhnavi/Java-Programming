import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

class NameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

public class comparatorex1 {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Rahul", 85));
        students.add(new Student(2, "Arun", 90));
        students.add(new Student(3, "Kumar", 75));
        students.add(new Student(4, "Bala", 80));

        Collections.sort(students, new NameComparator());

        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}
    