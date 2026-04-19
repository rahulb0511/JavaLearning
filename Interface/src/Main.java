import java.util.*;

// ✅ PART 1: What is Interface?
// Interface ek blueprint hota hai — jo batata hai *WHAT TO DO* but not *HOW TO DO*.
// It achieves 100% abstraction (pure rules define karta hai, logic nahi).

// ---------------------------------------------------------
// 1️⃣ BASIC INTERFACE DEFINITION
interface Bird {
    // by default public + abstract
    void fly();
}

// Implementation by concrete class
class Eagle implements Bird {
    @Override
    public void fly() {
        System.out.println("Eagle flies high in the sky!");
    }
}

// ---------------------------------------------------------
// 2️⃣ POLYMORPHISM EXAMPLE
class Hen implements Bird {
    @Override
    public void fly() {
        System.out.println("Hen can't fly high, but flaps wings!");
    }
}

class PolyExample {
    public static void main(String[] args) {
        Bird bird1 = new Eagle(); // Interface ref, object of Eagle
        Bird bird2 = new Hen();
        bird1.fly();
        bird2.fly();
    }
}

// ---------------------------------------------------------
// 3️⃣ MULTIPLE INHERITANCE USING INTERFACE
interface LandAnimal {
    boolean canBreathe();
}

interface WaterAnimal {
    boolean canBreathe();
}

// Multiple inheritance through interfaces only
class Crocodile implements LandAnimal, WaterAnimal {
    @Override
    public boolean canBreathe() {
        System.out.println("Crocodile can breathe both on land and water!");
        return true;
    }
}

// ---------------------------------------------------------
// 4️⃣ FIELDS & METHODS IN INTERFACE
interface BirdDetails {
    // All fields are implicitly public static final (MUST MUST MUST)
    int MAX_HEIGHT_FEET = 2000;

    // Abstract methods (public abstract by default), kuch ni diye h tb bhi by default public abstract hota hai
    void fly();
    void hasBeak();
}

class Sparrow implements BirdDetails {
    @Override
    public void fly() {
        System.out.println("Sparrow can fly up to: " + MAX_HEIGHT_FEET + " feet");
    }

    @Override
    public void hasBeak() {
        System.out.println("Sparrow has a small beak!");
    }
}

// ---------------------------------------------------------
// 5️⃣ ABSTRACT CLASS IMPLEMENTING INTERFACE
interface FlyingBird {
    void canFly();
    void noOfLegs();
}

//since abstract class me definition wale method bhi ho skte hai
// to ye interface ke method ka chahe to implemetation de skta hai aur chahe to skip kr skta hai
abstract class EagleAbstract implements FlyingBird {
    @Override
    public void canFly() {
        System.out.println("EagleAbstract: can fly very high");
    }

    public abstract void beakLength();
}

// Concrete class extends abstract class
//isme sare abstract and interface method jiska implementation baaki h usko krna hga
class WhiteEagle extends EagleAbstract {
    @Override
    public void noOfLegs() {
        System.out.println("WhiteEagle: has 2 legs");
    }

    @Override
    public void beakLength() {
        System.out.println("WhiteEagle: Beak length is 5cm");
    }
}

// ---------------------------------------------------------
// 6️⃣ NESTED INTERFACE (Interface inside Interface & Class)
interface BirdNest {
    void canFly();

    interface NonFlyingBird {
        void canRun();
    }
}

// Implement outer interface
class Crow implements BirdNest {
    public void canFly() {
        System.out.println("Crow can fly high");
    }
}

// Implement nested interface directly
class Penguin implements BirdNest.NonFlyingBird {
    public void canRun() {
        System.out.println("Penguin runs on ice!");
    }
}
// Implement nested interface directly
class PenguDada implements BirdNest, BirdNest.NonFlyingBird {
    public void canRun() {
        System.out.println("PenguDada, ice me bhaga!");
    }
    public void canFly() {
        System.out.println("kauwa udd");
    }
}

// ---------------------------------------------------------
// 7️⃣ INTERFACE INSIDE CLASS
//Nested interface inside class is implicitly public static
class Vehicle {

    // Nested Interface
    interface Electric {
        void batteryCapacity();
    }

    void vehicleType() {
        System.out.println("This is a vehicle");
    }
}

// Implement nested interface directly
class Tesla implements Vehicle.Electric {
    public void batteryCapacity() {
        System.out.println("Tesla battery: 100 kWh");
    }
}

// Class extending outer class + implementing nested interface
class ElectricBike extends Vehicle implements Vehicle.Electric {
    public void batteryCapacity() {
        System.out.println("E-Bike battery: 2 kWh");
    }
}



// ---------------------------------------------------------
// 7️⃣ INTERFACE vs ABSTRACT CLASS
/*
| Abstract Class                             | Interface |
|----------------                            |------------|
| uses 'abstract' keyword                    | uses 'interface' keyword |
| extends another class                      | can extend other interfaces only |
| can have both abstract + normal methods    | can have only abstract (before Java8) |
| can have any access modifier m             | all members public by default |
| supports single inheritance                | supports multiple inheritance |
*/

// ---------------------------------------------------------
// 8️⃣ JAVA 8 FEATURE → DEFAULT METHOD
interface Bird8 {
    void canFly();

    // Default method with body
    default int getMinFlyingHeight() {
        return 100;
    }   // aisa isliye kiya kyunki collection interface me stream fucntion add krna tha, agar ye ni hota to uske sare
        // child class me add krna pdta
}

class Eagle8 implements Bird8 {
    public void canFly() {
        System.out.println("Eagle8: Fly logic");
    }
}

// ---------------------------------------------------------
// 9️⃣ DEFAULT + INHERITANCE HANDLING
interface LivingThing {
    default boolean canBreathe() {
        System.out.println("LivingThing: can breathe!");
        return true;
    }
}

interface BirdLiving extends LivingThing {
    // Override parent’s default method
    default boolean canBreathe() {
        boolean res = LivingThing.super.canBreathe(); // call parent version
        System.out.println("BirdLiving: custom breathe behavior");
        return res;
    }
}

class Eagle9 implements BirdLiving {
    // uses default method from BirdLiving
}

// ---------------------------------------------------------
// 🔟 JAVA 8 FEATURE → STATIC METHOD IN INTERFACE
interface BirdStatic {
    static boolean canBreathe() {
        System.out.println("BirdStatic: breathing using static method");
        return true;
    }
}

class EagleStatic implements BirdStatic {
    void testStatic() {
        // Access static method via Interface name only
        if(BirdStatic.canBreathe()){
            System.out.println("sb changa si");
        }
    }
}

//Can We Override Static Method of Interface
//NO — Static methods are NOT overridden
class Eagle10 implements BirdStatic {

    // This is NOT overriding, ye naya method hai Eagle class ka, Interface wale static method se koi relation nahi
    public boolean canBreathe() {
        System.out.println("in class");
        return true;
    }


//    @Override   // ❌ COMPILATION ERROR, override ni kr skte, compiler error aa jayega
//    public boolean canBreathe() {
//        return true;
//    }
}

// ---------------------------------------------------------
// 11️⃣ JAVA 9 FEATURE → PRIVATE METHOD IN INTERFACE
interface Bird9 {
    void canFly();

    // Default method using private helpers
    default void minimumFlyingHeight() {
        myStaticPublic();
        myPrivate(); // call private non-static
        myPrivateStatic(); // call private static
    }

    static void myStaticPublic() {
        System.out.println("Static Public method called");
        myPrivateStatic();
    }

    private void myPrivate() {
        System.out.println("Private non-static method inside interface");
    }

    private static void myPrivateStatic() {
        System.out.println("Private static method inside interface");
    }
}

class Parrot implements Bird9 {
    @Override
    public void canFly() {
        System.out.println("Parrot can fly beautifully!");
    }
}

// ---------------------------------------------------------
// 🌟 MAIN TEST CLASS
public class Main {
    public static void main(String[] args) {

        System.out.println("=== Basic Interface ===");
        Bird b = new Eagle();
        b.fly();

        System.out.println("\n=== Polymorphism ===");
        PolyExample.main(null);

        System.out.println("\n=== Multiple Inheritance ===");
        Crocodile c = new Crocodile();
        c.canBreathe();

        System.out.println("\n=== Field & Method ===");
        Sparrow s = new Sparrow();
        s.fly();
        s.hasBeak();

        System.out.println("\n=== Abstract + Interface ===");
        WhiteEagle we = new WhiteEagle();
        we.canFly();
        we.noOfLegs();
        we.beakLength();

        System.out.println("\n=== Nested Interface ===");
        Crow crow = new Crow();
        crow.canFly();
        Penguin p = new Penguin();
        p.canRun();

        System.out.println("\n=== Default Method (Java 8) ===");
        Eagle8 e8 = new Eagle8();
        System.out.println("Min Fly Height: " + e8.getMinFlyingHeight());

        System.out.println("\n=== Default + Inheritance (Java 9) ===");
        Eagle9 e9 = new Eagle9();
        e9.canBreathe();

        System.out.println("\n=== Static Method (Java 8) ===");
        BirdStatic.canBreathe();

        System.out.println("\n=== Private Methods (Java 9) ===");
        Parrot parrot = new Parrot();
        parrot.minimumFlyingHeight();
    }
}
