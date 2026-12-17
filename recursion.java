public class recursion{
    static void display(int n){
        if (n == 0){
            return;
        }
        System.out.println(n);
        display(n-1);
    }
    public static void main(strinf[]args){
        display(5);
    }

}