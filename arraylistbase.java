import java.util.*;
public class arraylistbase{
    public static void main(String[]args){
        ArrayList<Integer>marks = new ArrayList<>();
        marks.add(80);
         marks.add(90);
          marks.add(70);
           marks.add(60);

           System.out.println("students marks:" + marks);
            System.out.println("total students counts:" + marks.size());
    }
}