import java.util.*;

public class examples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] numbers = input.trim().split("\\s+");

        List<Integer> validNumbers = new ArrayList<>();

        for (String num : numbers) {
            try {
                validNumbers.add(Integer.parseInt(num));
            } catch (NumberFormatException e) {
               
            }
        }

        if (validNumbers.isEmpty()) {
            System.out.println("no valid integer to calculate average");
        } else {
            double sum = 0;
            for (int number : validNumbers) {
                sum += number;
            }
            double average = sum / validNumbers.size();
            System.out.println("Average:" + average);
        }

        sc.close();
    }
}