import java.util.Scanner;
public class PasswordValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Password: ");
            String password = sc.nextLine();
            if (password.length() < 8) {
                throw new IllegalArgumentException(
                    "Password must contain atleast 8 characters"
                );
            }
            System.out.println("Password Accepted");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}