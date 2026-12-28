import java.util.Scanner;
class InvalidMarkException extends Exception {
    InvalidMarkException(String message) {
        super(message);
    }
}
public class StudentMarkss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter student marks: ");
            int marks = sc.nextInt();
           
            if (marks < 0 || marks > 100) {
                throw new InvalidMarkException("Invalid marks! Marks must be between 0 and 100.");
            }

            if (marks >= 35) {
                System.out.println("Student Passed!");
            } else {
                System.out.println("Student Failed!");
            }

        } catch (InvalidMarkException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}
