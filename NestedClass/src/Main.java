/*
========================================================
        🌟 NESTED CLASSES IN JAVA — COMPLETE NOTES
========================================================

👉 Nested Class = class inside another class

WHY USE?
✔ Logical grouping
✔ Better encapsulation
✔ Access control
✔ Cleaner code

--------------------------------------------------------
        TYPES OF NESTED CLASSES
--------------------------------------------------------

1. Static Nested Class
2. Non-Static Inner Class
3. Local Inner Class
4. Anonymous Class

--------------------------------------------------------
🔥 INTERVIEW GOLD
--------------------------------------------------------

✔ Static nested → outer object ki need nahi
✔ Inner class → outer object required
✔ Anonymous → no class name, one-time use
✔ Local → method ke andar limited scope

========================================================
*/


// ---------------------------------------------------
// 1️⃣ STATIC NESTED CLASS
/*
👉 static keyword use hota hai
👉 Outer object ki need nahi hoti

ACCESS:
✔ Only static members directly access
*/
class OuterStatic {
    static int data = 50;

    static class Inner {
        void show() {
            System.out.println("Static Nested Class: data = " + data);
        }
    }
}


// ---------------------------------------------------
// 2️⃣ NON-STATIC INNER CLASS
/*
👉 Outer class ka part hota hai
👉 Object ke saath tied hota hai

ACCESS:
✔ Can access private members of outer class

SYNTAX:
Outer.Inner obj = outer.new Inner();
*/
class OuterNonStatic {
    private int x = 10;

    class Inner {
        void display() {
            System.out.println("Inner Class: x = " + x);
        }
    }
}


// ---------------------------------------------------
// 3️⃣ LOCAL INNER CLASS
/*
👉 Method ke andar defined
👉 Scope limited hota hai

RULE:
✔ Only effectively final variables access kar sakta hai
*/
class OuterLocal {
    void outerMethod() {

        class LocalInner {
            void msg() {
                System.out.println("Local Inner Class");
            }
        }

        new LocalInner().msg();
    }
}


// ---------------------------------------------------
// 4️⃣ ANONYMOUS CLASS
/*
👉 No name class
👉 One-time use

USE CASE:
✔ Override methods quickly
✔ Event handling

🔥 INTERVIEW:
Lambda works ONLY for functional interface
(1 abstract method)
*/
abstract class Vehicle {
    abstract void run();
}

abstract class Vehicle2 {
    abstract void start();
    abstract void stop();
}


// ---------------------------------------------------
// 5️⃣ INHERITANCE IN NESTED CLASSES
/*
👉 Inner class bhi inherit ho sakti hai

CASE 1:
Same outer class → easy

CASE 2:
Static inner → directly extend

CASE 3:
Non-static inner → tricky (outer ref needed)
*/
class OuterInheritance {

    class Inner1 {
        void show() {
            System.out.println("Inner1");
        }
    }

    class Inner2 extends Inner1 {
        void display() {
            System.out.println("Inner2 extends Inner1");
        }
    }

    static class StaticInner {
        void msg() {
            System.out.println("Static Inner");
        }
    }
}

// Static inner inheritance
class ChildStaticInner extends OuterInheritance.StaticInner {
    void moreMsg() {
        System.out.println("Child of StaticInner");
    }
}


// ---------------------------------------------------
// 6️⃣ NON-STATIC INNER INHERITANCE (TRICKY)
/*
🔥 MOST ASKED INTERVIEW QUESTION

👉 Outer class reference dena padta hai

SYNTAX:
outer.super();
*/
class OuterParent {
    class InnerParent {
        void greet() {
            System.out.println("InnerParent");
        }
    }
}

class ChildInner extends OuterParent.InnerParent {

    ChildInner(OuterParent outer) {
        outer.super(); // VERY IMPORTANT
    }

    void greetAgain() {
        System.out.println("ChildInner");
    }
}


// ---------------------------------------------------
// 🌟 MAIN
public class Main {

    public static void main(String[] args) {

        System.out.println("=== STATIC NESTED ===");
        new OuterStatic.Inner().show();

        System.out.println("\n=== NON-STATIC INNER ===");
        OuterNonStatic outer = new OuterNonStatic();
        OuterNonStatic.Inner inner = outer.new Inner();
        inner.display();

        System.out.println("\n=== LOCAL INNER ===");
        new OuterLocal().outerMethod();

        System.out.println("\n=== ANONYMOUS ===");
        Vehicle v = new Vehicle() {
            void run() {
                System.out.println("Anonymous run()");
            }
        };
        v.run();

        System.out.println("\n=== ANONYMOUS (MULTIPLE METHODS) ===");
        Vehicle2 v2 = new Vehicle2() {
            void start() { System.out.println("Start"); }
            void stop() { System.out.println("Stop"); }
        };
        v2.start();
        v2.stop();

        System.out.println("\n=== INHERITANCE ===");
        OuterInheritance oi = new OuterInheritance();
        oi.new Inner2().display();

        new ChildStaticInner().moreMsg();

        System.out.println("\n=== NON-STATIC INHERITANCE ===");
        OuterParent op = new OuterParent();
        new ChildInner(op).greetAgain();
    }
}