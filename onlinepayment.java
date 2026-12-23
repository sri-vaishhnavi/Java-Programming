abstract class payment {
    double amount;
    String paymentName;

    payment(double amount, String paymentName) {
        this.amount = amount;
        this.paymentName = paymentName;
    }

    abstract void makepayment();
}

class upi extends payment {
    upi(double amount) {
        super(amount, "UPI");
    }

    @Override
    void makepayment() {
        System.out.println("Payment method: " + paymentName);
        System.out.println("Amount: " + amount);
        System.out.println("Enter UPI PIN");
        System.out.println("Payment successful");
    }
}

class creditcard extends payment {
    creditcard(double amount) {
        super(amount, "Credit Card");
    }

    @Override
    void makepayment() {
        System.out.println("Credit card payment through: " + paymentName);
        System.out.println("Amount: " + amount);
        System.out.println("Credit card payment successful!");
    }
}

class netbanking extends payment {
    netbanking(double amount) {
        super(amount, "Net Banking");
    }

    @Override
    void makepayment() {
        System.out.println("Payment method: " + paymentName);
        System.out.println("Amount: " + amount);
        System.out.println("Enter bank details");
        System.out.println("Payment successful");
    }
}

public class onlinepayment {
    public static void main(String[] args) {
        payment p1 = new upi(500);
        payment p2 = new creditcard(1500);
        payment p3 = new netbanking(2500);

        p1.makepayment();

        System.out.println();

        p2.makepayment();

        System.out.println();

        p3.makepayment();
    }
}

