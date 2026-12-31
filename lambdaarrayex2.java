import java.util.ArrayList;

public class lambdaarrayex2 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(16);
        numbers.add(19);
        numbers.add(20);
        numbers.add(50);


        numbers.replaceAll(n -> n * 2);

        numbers.forEach(number -> System.out.println(number));
    }
}