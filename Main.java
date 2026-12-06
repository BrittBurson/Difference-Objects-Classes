// A class is a blueprint used to create objects.
class Car {
    String brand;
    String color;

    // Constructor initializes the state of each new object.
    Car(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    // All Car objects can use this method.
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
    }
}

public class Main {
    public static void main(String[] args) {
        // Car is the class; these are two distinct instances (objects).
        Car myCar = new Car("Ford", "Black");
        Car familyCar = new Car("Chevrolet", "White");

        // Each object stores its own brand and color.
        System.out.println("My Car:");
        myCar.displayInfo();
        System.out.println();
        System.out.println("Family Car:");
        familyCar.displayInfo();
    }
}
