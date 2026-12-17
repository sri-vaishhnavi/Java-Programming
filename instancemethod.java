 class instancemethod{
    String studentName;
    int rollNumber;
    int mark;

    void display() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Mark: " + mark);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.studentName = "Arun";
        s1.rollNumber = 101;
        s1.mark = 90;

        s1.display();
    }
}