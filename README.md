# Difference-Objects-Classes

## Classes and Objects in Java

In Java, a class is a blueprint that describes the information and behaviors a particular type of object can have. A class can contain fields, constructors, and methods. For example, a `Car` class can define fields such as `brand` and `color`, along with a method that displays the car's information.

An object is an individual instance created from a class. When a program uses `new Car(...)`, Java creates a separate car object. Each object can hold different values for the fields defined by the class. In this project, `myCar` represents a black Ford, while `familyCar` represents a white Chevrolet. Both are created from the same `Car` class.

The main difference is that a class defines the structure and behavior, while an object is a specific instance that uses that structure and behavior. A class tells Java what a car object can contain and do; an object represents one particular car. Multiple objects can be created from one class, and their data can be different even though they share the same field and method definitions.

The `Main.java` example demonstrates this difference by creating two `Car` objects and calling `displayInfo()` on each one. The output shows that the objects have distinct values. This is useful because object-oriented programming allows developers to organize related data and behavior together and reuse a class to create many objects without rewriting the same code.

## Run the program

```bash
javac Main.java
java Main
```

## Expected output

```text
My Car:
Brand: Ford
Color: Black

Family Car:
Brand: Chevrolet
Color: White
```

## References

Oracle. (n.d.). *Classes and objects*. The Java Tutorials. https://docs.oracle.com/javase/tutorial/java/javaOO/index.html
