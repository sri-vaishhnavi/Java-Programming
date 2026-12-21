class getset {
    private String name;
    private int marks;

    // Setter method for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter method for name
    public String getName() {
        return name;
    }

    // Setter method for marks
    public void setMarks(int marks) {
        if (marks > 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }

    // Getter method for marks
    public int getMarks() {
        return marks;
    }

    public static void main(String[] args) {
        getset s = new getset();
        s.setName("ABC");
        s.setMarks(90);
        System.out.println("Name: " + s.getName());
        System.out.println("Marks: " + s.getMarks());
    }
}





