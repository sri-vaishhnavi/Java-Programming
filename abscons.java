abstract class food{
    //instance variable
    String foodname;
    //constructor
    food(String foodname){
        this.foodname = foodname;
    }
    //abstract method
    abstract void preparefood();
}
//child class
class pizza extends food{
    //constructor
    pizza(){
        super("pizza");
    }
    //
    @Override
    void preparefood(){
        System.out.println("preparing :" + foodname);
        System.out.println("Adding cheese");
        System.out.println(foodname + "ready");
    }
}
class burger extends food{
    //constructor
    burger(){
        super("burger");
    }
    //
    @Override
    void preparefood(){
        System.out.println("preparing :" + foodname);
        System.out.println("Adding veggies");
        System.out.println(foodname + "ready");
    }
}
public class abscons{
    public static void main(String[]args){
        food f1 = new pizza();
        food f2 = new burger();

        //calling
        f1.preparefood();
        System.out.println();
        f2.preparefood();
    }
}