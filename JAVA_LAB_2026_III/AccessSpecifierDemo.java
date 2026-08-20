// EXERCISE 03 ------ JAVA



class Student {

    public String name = "Arun";
    private int age = 21;
    protected String department = "MCA";
    String college = "Periyar University";   // Default access

    public void showPublic() {
        System.out.println("Public Name : " + name);
    }

    private void showPrivate() {
        System.out.println("Private Age : " + age);
    }

    protected void showProtected() {
        System.out.println("Protected Department : " + department);
    }

    void showDefault() {
        System.out.println("Default College : " + college);
    }

    public void displayAll() {
        showPublic();
        showPrivate();
        showProtected();
        showDefault();
    }
}

public class AccessSpecifierDemo {

    public static void main(String[] args) {

        Student s = new Student();

        System.out.println("Accessing Public Variable : " + s.name);
        System.out.println("Accessing Protected Variable : " + s.department);
        System.out.println("Accessing Default Variable : " + s.college);

        // Private variable cannot be accessed directly
        // System.out.println(s.age);

        s.displayAll();
    }
}