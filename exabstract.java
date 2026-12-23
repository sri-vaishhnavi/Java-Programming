abstract class animal{
    abstract void sound();
}
class dog extends Animal{
    @Override
    void sound(){
        System.out.println("dog barks");
    }

}
class cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat meows");
    }
}
public class exabstract{
    public static void main(String[]args){
        dog d = new dog();
        cat c = new cat();
        d.sound();
        c.sound();
    }
}