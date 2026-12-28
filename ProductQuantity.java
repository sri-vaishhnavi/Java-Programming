import java.util.Scanner;
public class ProductQuantity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Product Quantity: ");
            int quantity = sc.nextInt();
            if (quantity <= 0) {
                throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
                );
            }
            System.out.println("Product Quantity: " + quantity);
            System.out.println("Quantity Accepted");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}