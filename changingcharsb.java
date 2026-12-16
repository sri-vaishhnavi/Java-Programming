public class changingcharsb{
    public static void main(String[]args){
        StringBuilder sb = new StringBuilder("java");
        sb.settcharAt(1, 'a')
        System.out.println(sb.charAt());
    }
}