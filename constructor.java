class constructor{
    String name;
    int age;

    Student(){
        name = "ABC";
        age = 19;
    }
    void display(){
    System.out.println("Student name:" + name);
    System.out.println("Student age:" + age);
}
}
public class main{
    public static void main(string[]args)
    student s1 = new student();
    s1.display();
    
}