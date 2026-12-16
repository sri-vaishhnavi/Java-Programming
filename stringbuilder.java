public class stringbuilder{
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello World");
        sb.append(" Java");
        System.out.println("Append: " + sb);
        sb.insert(5, " Beautiful");
        System.out.println("Insert: " + sb);
        sb.delete(5, 15);
        System.out.println("Delete: " + sb);
        sb.deleteCharAt(5);
        System.out.println("Delete CharAt: " + sb);
        sb.replace(0, 5, "Hi");
        System.out.println("Replace: " + sb);
        sb.reverse();
        System.out.println("Reverse: " + sb);
        sb.reverse();
        System.out.println("Length: " + sb.length());
        System.out.println("CharAt: " + sb.charAt(0));
        sb.setCharAt(0, 'J');
        System.out.println("SetCharAt: " + sb);
    }
}
