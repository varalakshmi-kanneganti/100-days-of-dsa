package OOPs;

class Calculator {
    static void add(int a, int b) {
        System.out.println("Sum = " + (a + b));
    }
}
public class StaticMethod {
    public static void main(String[] args) {

        Calculator.add(10, 20);
    }
}
