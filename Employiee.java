
class Employee {
    String Empid = "E1001";
    String Name = "Arun";
    double salary = 150000.00;

    void displayempdetails() {
        System.out.println("Empid: " + Empid);
        System.out.println("Name: " + Name);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {
}

class Manager extends Employee {
}

public class Employiee {
    public static void main(String[] args) {

        Developer d = new Developer();
        Manager m = new Manager();

        d.displayempdetails();
        m.displayempdetails();
    }
}
