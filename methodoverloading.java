public class methodoverloading{
    static int subtract(int a, int b){
        return a - b;
    }
    static int subtract(int a, int b, int c){
        return a - b - c;
    }
    static double subtract(double a , double b){
        return a - b;
    }

    public static void main(String[]args){
        System.out.println(subtract(45, 78));
        System.out.println(subtract(77, 55, 44));
        System.out.println(subtract(45.66, 82.44));
}
}