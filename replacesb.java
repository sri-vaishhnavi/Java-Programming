public class replacesb{
    public static void main(String[]args){
        StringBuilder sb = new StringBuilder("Hello java");
        sb.replace(6, 10, "world");
        System.out.println(sb);
    }
}