class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class dog extends Animal{
    void bark(){
        System.out.println("dog is barking");

    }
}
class cat extends dog{
    void meow(){
        System.out.println("cat is meowing");
    }
}
public class Animall{
    public static void main(String[]args){
        dog d = new dog();
        cat c = new cat();

        d.eat();
        d.bark();
        c.meow();
    }
}