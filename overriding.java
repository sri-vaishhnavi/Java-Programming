class payment{
    void pay(String mode, double amount){
        System.out.println("paying:" + amount + "via" + mode);
    }
}
class Upipayment extends payment{
    @Override
    void pay(String mode, double amount){
        System.out.println("Zero-fee UPI" + amount + "mode");
    }
}
public class overriding{
    public static void main(String[]args){
        payment p = new Upipayment();
        p.pay("Gpay" , 1200.50);
    }
}