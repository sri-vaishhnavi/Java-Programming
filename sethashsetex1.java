import java.util.*;

public class sethashsetex1 {
    public static void main(String[] args) {
        HashSet<String> course = new HashSet<>();

        course.add("IT");
        course.add("IT");
        course.add("EEE");
        course.add("ECE");
        course.add("MECH");
        course.add("AIDS");

        System.out.println("Available course");
        System.out.println(course);
        System.out.println("course count:" + course.size());

        System.out.println("MECH exists: " + course.contains("MECH"));

        course.remove("ECE");
        System.out.println("remove the 4th element:");
        System.out.println("display the course:" + course);
    }
}


