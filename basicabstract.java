abstract class vechicle{
    void start(){
        System.out.println("vechicle is starting");
    }
}
class car extends vechicle{
    void drive(){
        System.out.println("car is moving");
    }
}
public class basicabstract{
    public static void main(String[]args){
        car c = new car();
        c.start();
        c.drive();
    }
}            
