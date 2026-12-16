public class string1 {
    public static void main(String[] args) {
        String name="java";
        name=name.concat("programming");
        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.charAt(1));
        
        String s1="java";
        String s2="java";
      
        String s3=new String("java");
        System.out.println(s1==s3);
        System.out.println((s1).equals(s3));


        String n1=" Java ";
        String n2="python";
        String n3="welcome";
        int n4=32;
        String n5="50";
        System.out.println(n1 +s2);

        System.out.println(n1.concat(n2));
        System.out.println(n1);
        System.out.println(n1.substring(2));
        System.out.println(n1.substring(0,3));

        System.out.println(n1.trim());

        System.out.println(n1.toUpperCase());
        System.out.println(n1.toLowerCase());

        System.out.println(n1.contains("a"));
        System.out.println(n1.indexOf("a"));
        System.out.println(n1.lastIndexOf("a"));
        System.out.println(n1.startsWith("a"));
        System.out.println(n1.endsWith("a"));

        String s8="java,java,java";
        System.out.println(s8.replace("java","python"));
        System.out.println(s8.replaceFirst("java","python"));
        System.out.println(s8.replaceAll("java","python"));
        String[] arr=s8.split(",");
      
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }


    }
}
