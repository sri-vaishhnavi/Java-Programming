
class Employee {
    private int salary = 30000;
    int age = 20;
    protected String dept = "IT";
    public String name = "XYZ";

    public void displaydetails() {
        System.out.println("Salary: " + salary);
        System.out.println("Age: " + age);
        System.out.println("Department: " + dept);
        System.out.println("Name: " + name);
    }
}

public class Employeee {
    public static void main(String[] args) {

        Employee e = new Employee();

        e.displaydetails();

        System.out.println("Name: " + e.name);
        System.out.println("Age: " + e.age);
        System.out.println("Department: " + e.dept);
    }
}
