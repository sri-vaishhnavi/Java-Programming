import java.util.*;
public class listempsly1 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    ArrayList<Integer> salary=new ArrayList<>();
    for(int i=0;i<5;i++){
        salary.add(sc.nextInt());
    }
    System.out.println(salary);
    System.out.println(salary.size());
    System.out.println(salary.contains(25000));
    salary.set(3,500000);
    System.out.println(salary);
}
}
