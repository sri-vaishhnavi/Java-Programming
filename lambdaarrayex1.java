import java.util.ArrayList;
public class lambdaarrayex1{
    public static void main(String[]args){
        ArrayList<String> names = new ArrayList<>();
        names.add("dev");
          names.add("vijay");
            names.add("radhi");
              names.add("reena");
                names.add("arjun");

                names.forEach(name -> System.out.println(name));
    }
}