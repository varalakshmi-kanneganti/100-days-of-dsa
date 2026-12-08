package OOPs;
class StudentGetter {
    private String name = "Varalakshmi";
    public String getName() {
        return name;
    }
}
public class Getters {
    public static void main(String args[]) {
        StudentGetter s1 = new StudentGetter();

        System.out.println(s1.getName());
    }
}
