import java.util.*;

public class listitrex1 {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("english");
        subjects.add("java");
        subjects.add("python");
        subjects.add("uiux");
        subjects.add("data analytics");

        ListIterator<String> itr = subjects.listIterator();
        System.out.println("Forward");
        while (itr.hasNext()) {
            String name = itr.next();
            System.out.println(name);
        }

        System.out.println("backward");
        while (itr.hasPrevious()) {
            String name = itr.previous();
            System.out.println(name);                                                                                  
        }
    }
}                     