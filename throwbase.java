import java.util.scanner;
public class throwbase{
    public static void main(String[]args){
        scanner sc = new scanner(System in);
        System.out.println("Enter balance");
        int balance = sc.nextInt();
         System.out.println("Enter amount");
          int amount = sc.nextInt();

          try{
            if (amount <= 0){
                throw new illegalargumentexception("invalid withdrawal");
            }
          }

    }
}