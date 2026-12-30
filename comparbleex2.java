import java.util.*;
class employee implements Comparable<employee>{
    int empid;
    String empname;
    int empsalary;

    employee(int empid, String empname, int empsalary){
        this.empid = empid;
        this.empname = empname;
        this.empsalary = empsalary;
    }
    public int compareTo(employee e){
        return this.empsalary - empsalary;
    }
}
public class comparbleex2{
    public static void main(String[]args){
        ArrayList<employee>employees = new ArrayList<>();
         employees.add(new employee(101, "abc", 10000));
         employees.add(new employee(102, "sri", 20000));
          employees.add(new employee(103, "saasha", 33000));
           employees.add(new employee(104, "gopi", 40000));

           Collections.sort(employees);

           System.out.println("employees sorted by salary");
           for (employee e : employees){
            System.out.println(e.empid + " == " + e.empname + " == " + e.empsalary);
           }
    }
}
