package OOPs;
class Address{
    String city;
    Address(String city){
        this.city = city;
    }
}
class ShallowStudent{
    String name;
    Address address;
    
    ShallowStudent(String name,Address address){
        this.name = name;
        this.address = address;
    }
    //Shallow Constructor
    ShallowStudent(ShallowStudent s){
        this.name = s.name;
        this.address = s.address;
    }
}
public class ShallowStudent1{
    public static void main(String args[]){
    Address a1 = new Address("Hyderabad");
    ShallowStudent s1 = new ShallowStudent("Lalli",a1);
    ShallowStudent s2 = new ShallowStudent(s1);
    System.out.println(s1.address.city);
    System.out.println(s2.address.city);
}
}
