class employee{
    void salary(double salary){
        System.out.println("employee bonus");
    }
}
class manager extends employee{
    @Override
    void salary(double salary){
        double bonus = salary*15/100;
        System.out.println("salary:" + bonus);
        System.out.println("manager bonus :" + bonus);

    }
}
public class overrideq2{
    public static void main(String[]args){
        manager m = new manager();
        m.salary(50000);


    }
}