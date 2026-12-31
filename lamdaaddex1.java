import java.util.function.BiFunction;
public class lamdaaddex1{
    public static void main(String[]args){
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        int result = add.apply(10, 20);
        System.out.println("sum:" + result);
    }
}