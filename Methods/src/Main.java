/*
========================================================
        🌟 METHODS IN JAVA — COMPLETE NOTES
========================================================

👉 Method = block of code to perform a task

BENEFITS:
✔ Code reuse
✔ Readability
✔ Modularity

SYNTAX:
access_modifier return_type methodName(parameters)

--------------------------------------------------------
🔥 INTERVIEW GOLD:
✔ Overloading → compile-time polymorphism
✔ Overriding → runtime polymorphism
✔ Static → class level
✔ Instance → object level
========================================================
*/


// ----------------------------------------------------
// 1️⃣ USER DEFINED METHOD
/*
👉 Created by programmer
👉 Used for custom logic
*/
class Calculator {
    int add(int a, int b) {
        return a + b;
    }
}


// ----------------------------------------------------
// 2️⃣ PREDEFINED METHOD
/*
👉 Already available in Java libraries
👉 Example: Math.sqrt(), System.out.println()

📌 No need to implement — just use
*/
class PredefinedExample {
    void show() {
        System.out.println("Square root of 25 = " + Math.sqrt(25));
    }
}


// ----------------------------------------------------
// 3️⃣ STATIC METHOD
/*
👉 Belongs to class, not object
👉 Called using ClassName.method()

📌 Cannot access non-static directly
📌 Memory efficient (one copy)
*/
class StaticExample {
    static void greet() {
        System.out.println("Hello from Static Method 👋");
    }
}


// ----------------------------------------------------
// 4️⃣ INSTANCE METHOD
/*
👉 Belongs to object
👉 Need object to call

📌 Can access both static & non-static
*/
class InstanceExample {
    void showMessage() {
        System.out.println("This is a Non-Static Method");
    }
}


// ----------------------------------------------------
// 5️⃣ PARAMETERIZED METHOD
/*
👉 Takes input parameters

📌 Improves flexibility
*/
class ParameterExample {
    void multiply(int a, int b) {
        System.out.println("Product = " + (a * b));
    }
}


// ----------------------------------------------------
// 6️⃣ METHOD OVERLOADING
/*
👉 Same method name, different parameters

RULES:
✔ Parameter type or count must differ
❌ Return type alone not enough

📌 Compile-time polymorphism
*/
class OverloadExample {
    void display() {
        System.out.println("No parameters");
    }

    void display(String msg) {
        System.out.println("Message: " + msg);
    }

    void display(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }
}


// ----------------------------------------------------
// 7️⃣ METHOD OVERRIDING
/*
👉 Child class modifies parent method

RULES:
✔ Same method signature
✔ Runtime decision

📌 Runtime polymorphism
*/
class Parent {
    void show() {
        System.out.println("Parent show()");
    }
}

class Child extends Parent {
    @Override
    void show() {
        System.out.println("Child overridden show()");
    }
}


// ----------------------------------------------------
// 8️⃣ ABSTRACT METHOD
/*
👉 No implementation (only declaration)
👉 Must be implemented in child

📌 Used for abstraction
*/
abstract class Shape {
    abstract void draw();
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing Circle 🟢");
    }
}


// ----------------------------------------------------
// 9️⃣ FINAL METHOD
/*
👉 Cannot be overridden

WHY?
✔ Prevent modification
✔ Security / fixed behavior
*/
class Animal {
    final void sound() {
        System.out.println("Animal sound 🐾");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barking 🐶");
    }
}


// ----------------------------------------------------
// 🔟 VARARGS METHOD
/*
👉 Variable number of arguments

RULES:
✔ Only one varargs allowed
✔ Must be last parameter

📌 Internally treated as array
*/
class VarArgsExample {
    void sum(int... numbers) {
        int total = 0;
        for (int n : numbers) total += n;
        System.out.println("Varargs Sum = " + total);
    }
}


// ----------------------------------------------------
// 🌟 MAIN CLASS
public class Main {
    public static void main(String[] args) {

        System.out.println("=== METHODS DEMO ===");

        // User Defined
        Calculator c = new Calculator();
        System.out.println("Sum = " + c.add(10, 20));

        // Predefined
        new PredefinedExample().show();

        // Static
        StaticExample.greet();

        // Instance
        new InstanceExample().showMessage();

        // Parameterized
        new ParameterExample().multiply(5, 4);

        // Overloading
        OverloadExample o = new OverloadExample();
        o.display();
        o.display("Hello");
        o.display(5, 10);

        // Overriding
        Parent p = new Child();
        p.show();

        // Abstract
        Shape s = new Circle();
        s.draw();

        // Final
        Dog d = new Dog();
        d.sound();
        d.bark();

        // Varargs
        new VarArgsExample().sum(10, 20, 30, 40);
    }
}