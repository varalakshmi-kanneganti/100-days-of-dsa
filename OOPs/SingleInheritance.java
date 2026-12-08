package OOPs;
class Animal{
    void Eat(){
        System.out.println("Dog Eats");
    }
}
class Dog extends Animal{
    void Bark(){
        System.out.println("Dog barks");
    }
}
public class SingleInheritance {
    public static void main (String args[]){
        Dog d = new Dog();
        d.Eat();
        d.Bark();
    }
}
