import java.util.function.Consumer;

public class lambdaex1 {
    public static void main(String[] args) {
        Consumer<String> display = name -> {
            System.out.println("Student name :" + name);
        };
        display.accept("ABC");
    }
}