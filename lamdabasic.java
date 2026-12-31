public class lambdabasic{
    public static void main(String[]args){
        Runnable r = () -> {
            System.out.println("hello java")
        };
        r.run();
    }
}