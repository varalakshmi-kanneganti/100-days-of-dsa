package OOPs;

class Student {

    int rollNo;
    String name;
    static String college = "ABC College";

    Student(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo + " " + name + " " + college);
    }
}

public class StaticVariable {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Ram");
        Student s2 = new Student(102, "Sam");

        s1.display();
        s2.display();
    }
}
