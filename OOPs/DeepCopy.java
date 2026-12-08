package OOPs;
class DeepAddress {
    String city;
    DeepAddress(String city) {
        this.city = city;
    }
    // Copy constructor
    DeepAddress(DeepAddress a) {
        this.city = a.city;
    }
}
class DeepStudent {
    String name;
    DeepAddress address;
    DeepStudent(String name, DeepAddress address) {
        this.name = name;
        this.address = address;
    }
    // Deep Copy Constructor
    DeepStudent(DeepStudent s) {
        this.name = s.name;
        this.address = new DeepAddress(s.address);
    }
}

public class DeepCopy {
    public static void main(String[] args) {
        DeepAddress a1 = new DeepAddress("Hyderabad");
        DeepStudent s1 = new DeepStudent("Lalli", a1);
        DeepStudent s2 = new DeepStudent(s1);
        s2.address.city = "Chennai";
        System.out.println(s1.name + " " + s1.address.city);
        System.out.println(s2.name + " " + s2.address.city);
    }
}
