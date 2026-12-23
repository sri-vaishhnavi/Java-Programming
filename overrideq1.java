class vechicle{
    void sound(){
        System.out.println("vechicle sounds");
    }
}
class car extends vechicle{
    @Override
    void sound(){
        System.out.println("car sound");
    }
}
class bike extends vechicle{
    void sound(){
        System.out.println("bike sound");
    }
}
class bus extends vechicle{
    void sound(){
        System.out.println("bus sound");
    }
}
public class overrideq1{
    public static void main(String[]args){
        vechicle v = new vechicle();
        car c = new car();
        bike b = new bike();
        bus s = new bus();

        v.sound();
        c.sound();
        b.sound();
        s.sound();
    }
}