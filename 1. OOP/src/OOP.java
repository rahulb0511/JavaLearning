/*
===========================================
        JAVA OOPS - QUICK REVISION
===========================================

OOPS = Object Oriented Programming

4 Pillars:
1. Abstraction   → Implementation hide
2. Encapsulation → Data hiding
3. Inheritance   → Code reuse
4. Polymorphism  → Same method, diff behavior

-------------------------------------------
KEY INTERVIEW POINT:
Always explain using flow from main()
===========================================
*/


/*
===========================================
            CLASS & OBJECT
===========================================

Class = Blueprint
Object = Instance of class

Object has:
- State (variables)
- Behavior (methods)
*/
class Student {
    int age;
    String name;
    String address;

    void updateAddress(String addr) {
        this.address = addr;
    }

    int getAge() {
        return age;
    }
}


/*
===========================================
            ENCAPSULATION
===========================================

👉 Data hiding using private variables
👉 Access via getters/setters

Benefits:
✔ Security
✔ Controlled access
✔ Loose coupling
*/
class Dog {
    private String color;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}


/*
===========================================
            INHERITANCE
===========================================

👉 Child inherits parent properties

Keyword: extends

Types:
- Single
- Multilevel
- Hierarchical

NOTE:
Java does NOT support multiple inheritance (class)
*/
class Vehicle {
    boolean engine = true;

    boolean getEngine() {
        return engine;
    }
}

class Car2 extends Vehicle {
    String type;

    String getCarType() {
        return type;
    }
}


/*
===========================================
            ABSTRACTION
===========================================

👉 Hide implementation, show functionality

Achieved using:
- Interface
- Abstract class

Real life example:
Car brake → working hidden
*/
interface Car {
    void applyBrake();
}

class CarImpl implements Car {
    public void applyBrake() {
        // internal steps hidden
        System.out.println("Brake applied, car stopped");
    }
}


/*
===========================================
            POLYMORPHISM
===========================================

👉 Same method name, different behavior

Types:
1. Compile Time → Overloading
2. Runtime      → Overriding
*/

// Method Overloading
class Sum {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

// Method Overriding
class A {
    int getValue() {
        return 1;
    }
}

class B extends A {
    int getValue() {
        return 2;
    }
}


/*
===========================================
            RELATIONSHIPS
===========================================

IS-A  → Inheritance
HAS-A → Composition / Association

Aggregation:
- Objects independent

Composition:
- Objects dependent
*/

class Engine {}

class Bike {
    Engine engine; // HAS-A relationship
}


/*
===========================================
            MAIN METHOD (ENTRY POINT)
===========================================

👉 Code execution starts here
👉 Use this to explain all concepts in interview
*/
public class OOP {

    public static void main(String[] args) {

        System.out.println("===== OOPS DEMO START =====");

        // 1. CLASS & OBJECT
        Student s1 = new Student();
        s1.age = 22;
        s1.name = "Rahul";
        s1.updateAddress("Bangalore");
        System.out.println("Student Age: " + s1.getAge());

        // 2. ENCAPSULATION
        Dog d = new Dog();
        d.setColor("Black");
        System.out.println("Dog Color: " + d.getColor());

        // 3. INHERITANCE
        Car2 car = new Car2();
        System.out.println("Car has engine: " + car.getEngine());

        // 4. ABSTRACTION
        Car carObj = new CarImpl();
        carObj.applyBrake();

        // 5. POLYMORPHISM - OVERLOADING
        Sum sum = new Sum();
        System.out.println("Sum(2,3): " + sum.add(2, 3));
        System.out.println("Sum(2,3,4): " + sum.add(2, 3, 4));

        // 6. POLYMORPHISM - OVERRIDING
        A obj = new B();
        System.out.println("Overridden value: " + obj.getValue());

        // 7. HAS-A RELATIONSHIP
        Bike bike = new Bike();
        bike.engine = new Engine();
        System.out.println("Bike has engine: " + (bike.engine != null));

        System.out.println("===== OOPS DEMO END =====");
    }
}