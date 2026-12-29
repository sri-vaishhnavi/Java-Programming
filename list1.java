import java.util.*;
public class list1{
    public static void main(String[]args){
        List<String>things = new ArrayList();
        things.add("milk");
        things.add("bread");
        things.add("chaki powder");
        things.add("sugar");
        things.add("chakies");
        things.add("chakies creams");
        System.out.println("list the things:" + things);
        things.set(2,"bread");
        System.out.println("After updating things:" + things);
        things.contains("sugar");
        System.out.println("the fifth element is exists");
        things.remove(4);
        System.out.println("remove the 4th element:");
        System.out.println("display the all element");

    }
}