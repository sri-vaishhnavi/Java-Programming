import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

    static void playGame() {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};

        System.out.print("Enter rock, paper, or scissors: ");
        String user = sc.nextLine().toLowerCase();

        int index = random.nextInt(3);
        String computer = choices[index];

        System.out.println("Computer chose: " + computer);

        if (user.equals(computer)) {
            System.out.println("It's a Tie!");
        }
        else if (user.equals("rock") && computer.equals("scissors")) {
            System.out.println("You Win!");
        }
        else if (user.equals("paper") && computer.equals("rock")) {
            System.out.println("You Win!");
        }
        else if (user.equals("scissors") && computer.equals("paper")) {
            System.out.println("You Win!");
        }
        else if (user.equals("rock") || user.equals("paper") || user.equals("scissors")) {
            System.out.println("Computer Wins!");
        }
        else {
            System.out.println("Invalid Input!");
        }
    }

    public static void main(String[] args) {
        playGame();
    }
}


