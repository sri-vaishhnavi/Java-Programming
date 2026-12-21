class EmployeeDetails {
    int id;
    String name;
    int salary;

    EmployeeDetails(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class Employee {
    public static void main(String[] args) {

        EmployeeDetails e1 = new EmployeeDetails(101, "Arun", 25000);
        EmployeeDetails e2 = new EmployeeDetails(102, "Bala", 40000);
        EmployeeDetails e3 = new EmployeeDetails(103, "Kumar", 30000);

        if (e1.salary > e2.salary && e1.salary > e3.salary) {
            e1.display();
        }
        else if (e2.salary > e1.salary && e2.salary > e3.salary) {
            e2.display();
        }
        else {
            e3.display();
        }
    }
}