import java.util.*;

public class stackbase {
    public static void main(String[] args) {
        Stack<Integer> numbers = new Stack<>();
        numbers.push(1);
        numbers.push(3);
        numbers.push(7);
        numbers.push(9);
        numbers.push(4);

        System.out.println("display the position from the top: " + numbers.search(7));
        numbers.pop();
        System.out.println("remaining stack: " + numbers);
    }
}