interface person {
    void study();
}

interface employee {
    void work();
}

class Student implements person, employee {
    public void study() {
        System.out.println("the person is studying");
    }

    public void work() {
        System.out.println("the person is working");
    }
}

public class interfaceex {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.study();
        obj.work();
    }
}