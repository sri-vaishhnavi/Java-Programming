import java.util.*;
public class sortingcollex1{
    public static void main(String[]args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(50);
        marks.add(60);
        marks.add(70);
        marks.add(80);
        marks.add(90);

        Collections.sort(marks);
        System.out.println("Ascending order");
        System.out.println(marks);

        Collections.sort(marks, Collections.reverseOrder());
        System.out.println("Descending order");
        System.out.println(marks);
    }
}