import java.util.Scanner;

public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            try {
                System.out.print("Enter Basic Salary: ");
                double basicSalary = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Bonus: ");
                double bonus = Double.parseDouble(sc.nextLine());

                double finalSalary = basicSalary + bonus;

                System.out.println("\nEmployee Name: " + name);
                System.out.println("Basic Salary: " + basicSalary);
                System.out.println("Bonus: " + bonus);
                System.out.println("Final Salary: " + finalSalary);

            } catch (NumberFormatException e) {
                System.out.println("Inner Catch: Invalid numeric input!");
            }

        } catch (Exception e) {
            System.out.println("Outer Catch: Invalid Employee Details!");
        }

        sc.close();
    }
}