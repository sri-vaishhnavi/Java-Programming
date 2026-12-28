public class exceptionbase{
    public static void main(String[]){
        try{
            int a = 10;
            int b = 0;
            int result = a/b;
            System.out.println(result);
        }catch (arithmeticexception e){
            System.out.println("it is not divisible by 0");
        }
        System.out.println(" program compiler ");
    }
}

