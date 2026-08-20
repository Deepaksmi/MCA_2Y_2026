// EXERCISE  01 ---- JAVA


interface Exam {
    void calculatePercentage();
}

public class Student implements Exam {

    String name;
    int mark1, mark2;

    Student(String name, int mark1, int mark2) {
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
    }

    public void calculatePercentage() {
        int total = mark1 + mark2;
        float percentage = total / 2.0f;
        System.out.println("Percentage : " + percentage + "%");
    }

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Mark 1 : " + mark1);
        System.out.println("Mark 2 : " + mark2);
    }

    public static void main(String[] args) {
        Student s = new Student("Arun", 85, 90);
        s.display();
        s.calculatePercentage();
    }
}