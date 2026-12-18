public class bank {

    String bankname;
    String accountname;
    long accountnumber;
    int accountbalance;

    void display() {
        System.out.println("Enter bank name : " + bankname);
        System.out.println("Enter account name : " + accountname);
        System.out.println("Enter account number : " + accountnumber);
        System.out.println("Enter your account balance : " + accountbalance);
    }

    public static void main(String[] args) {
        bank s1 = new bank();

        s1.bankname = "indian bank";
        s1.accountname = "sri";
        s1.accountnumber = 1072329173L;
        s1.accountbalance = 10000;

        s1.display();
    }
}