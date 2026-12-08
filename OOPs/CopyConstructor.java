package OOPs;
class CopyStudent {
    String name;
    int age;
    // Normal Constructor
    CopyStudent(String name, int age) {
        this.name = name;
        this.age = age;
    }
    // Copy Constructor
    CopyStudent(CopyStudent s) {
        this.name = s.name;
        this.age = s.age;
    }
    void display() {
        System.out.println(name + " " + age);
    }
}
public class CopyConstructor {
    public static void main(String[] args) {
        CopyStudent s1 = new CopyStudent("Rahul", 20);
        CopyStudent s2 = new CopyStudent(s1);
        s1.display();
        s2.display();
    }
}
