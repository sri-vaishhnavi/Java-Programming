import java.util.Scanner;

public class demo {
    static void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("not eligible");
        }
        System.out.println("eligible for registration");
    }
          
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age");
        int age = sc.nextInt();

        try {
            checkAge(age);
        } catch (Exception e) {
            System.out.println("error");
        }

        sc.close();
    }
}
