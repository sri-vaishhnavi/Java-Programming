import java.util.function.Function;
public class cubecalc{
    public static void main(String[]args){
        Function<Integer, Integer> calculate = number -> {
            int cube = number = number;
            return cube;

        };
        int result = calculate.apply(5);
        System.out.println("cube:" + result);
    }
}