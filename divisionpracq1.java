import java.util.Scanner;

class invalidexception extends exception{
invalidexception(String messags){
    super(Message);
}
}

    public class divisionpracq1 {
    static void divide() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextdouble();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        try {
            if (b == 0) {
                throw new ArithmeticException("Cannot divide by zero");
            }
            int result = a / b;
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        divide();
    }
    sc.close( );
}