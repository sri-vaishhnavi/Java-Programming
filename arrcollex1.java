import java.util.*;
public class arrcollex1{
    public static void main(String[]args){
        ArrayList<String>students = new ArrayList<>();
        students.add("akil");
        students.add("bob");
        students.add("charlie");
        students.add("priya");

        Iterator<String>itr = students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
        if (name.equals("akil")){
            itr.remove();
        }
        }
        System.out.println("updated students list");
        System.out.println(students);
    
    }
}
