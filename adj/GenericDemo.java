// Program to demonstrate methods and constructors in Generics
class GenericClass<T> {   // Generic class with type parameter T
    private T value;

    // Generic constructor
    GenericClass(T val) {
        value = val;
    }

    // Generic method (independent of class type parameter)
    public <U> void showBoth(T t, U u) {
        System.out.println("T value: " + t);
        System.out.println("U value: " + u);
    }

    // Method to display the value stored in object
    public void display() {
        System.out.println("Value: " + value);
        System.out.println("Type of T: " + value.getClass().getName());
    }
}

public class GenericDemo {
    public static void main(String[] args) {
        // Create object of GenericClass with Integer type
        GenericClass<Integer> obj1 = new GenericClass<>(100);
        obj1.display();

        // Create object of GenericClass with String type
        GenericClass<String> obj2 = new GenericClass<>("Vishnu");
        obj2.display();

        // Demonstrate generic method (different type parameters)
        obj1.showBoth(200, "Hello");
        obj2.showBoth("AI & ML", 99.9);
    }
}
