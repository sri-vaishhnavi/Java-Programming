public class bankaccount {
    // Private variable - data hiding
    private double balance;

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited:" + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn:" + amount);
        } else {
            System.out.println("Insufficient amount");
        }
    }

    // Method to display amount
    public void displayBalance() {
        System.out.println("Current balance:" + balance);
    }

    public static void main(String[] args) {
        // Creating object
        bankaccount account = new bankaccount();
        account.deposit(5000);
        account.withdraw(2000);
        account.displayBalance();
    }
}