import java.util.*;
public class linkedhashsetex1{
    public static void main(String[]args){
        LinkedHashSet<String>language = new  LinkedHashSet<>();

        language.add("tamil");
        language.add("english");
        language.add("hindi");
        language.add("telungu");
        language.add("kannada");
        language.add("korean");

        System.out.println("The spoken languages");
        System.out.println(language);

        System.out.println("korean exists:" + language.contains("korean"));
        language.remove("tamil");
        System.out.println("the first language is removed");
        System.out.println("display the all languages:" + language);
    }
}