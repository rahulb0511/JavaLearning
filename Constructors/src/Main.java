/*
========================================================
        🌟 CONSTRUCTORS IN JAVA — COMPLETE NOTES
========================================================

👉 Constructor = special method used to initialize object

KEY RULES:
✔ Name same as class
✔ No return type (not even void)
✔ Called automatically when object is created

--------------------------------------------------------
🔥 IMPORTANT INTERVIEW POINTS
--------------------------------------------------------

✔ Constructor is NOT inherited
✔ Constructor CAN be overloaded
✔ Constructor CANNOT be:
    ❌ static
    ❌ final
    ❌ abstract

WHY?
👉 static → belongs to class, constructor → object init
👉 final → no overriding needed
👉 abstract → must have body

--------------------------------------------------------
🔥 DEFAULT vs NO-ARG
--------------------------------------------------------

✔ Default Constructor:
   → JVM provides (only if no constructor defined)

✔ No-Arg Constructor:
   → User-defined empty constructor

========================================================
*/


// 1️⃣ PARENT CLASS
class Vehicle {
    String brand;
    int year;

    /*
    ----------------------------------------------------
    👉 NO-ARG CONSTRUCTOR
    ----------------------------------------------------
    ✔ Used to set default values
    */
    Vehicle() {
        System.out.println("Vehicle: No-Arg Constructor Called");
        brand = "Unknown";
        year = 2000;
    }

    /*
    ----------------------------------------------------
    👉 PARAMETERIZED CONSTRUCTOR
    ----------------------------------------------------
    ✔ Used to initialize with custom values
    */
    Vehicle(String brand, int year) {
        System.out.println("Vehicle: Parameterized Constructor Called");
        this.brand = brand;
        this.year = year;
    }
}


// -----------------------------------------------------------

// 2️⃣ CHILD CLASS
class Car extends Vehicle {
    String model;
    double price;

    /*
    ----------------------------------------------------
    👉 CONSTRUCTOR FLOW (VERY IMPORTANT)
    ----------------------------------------------------
    ✔ Parent constructor always called FIRST
    ✔ Default → super() automatically

    FLOW:
    Child → Parent → Child
    */

    // NO-ARG
    Car() {
        // super() → implicit call
        System.out.println("Car: No-Arg Constructor Called");
        model = "Generic";
        price = 10000;
    }

    /*
    ----------------------------------------------------
    👉 PARAMETERIZED + SUPER()
    ----------------------------------------------------
    ✔ super() used to call parent constructor

    ⚠️ INTERVIEW TRAP:
    If parent has NO default constructor →
    ❗ super(...) MUST be called manually
    */
    Car(String brand, int year, String model, double price) {
        super(brand, year); // mandatory in this case
        System.out.println("Car: Parameterized Constructor Called");
        this.model = model;
        this.price = price;
    }

    /*
    ----------------------------------------------------
    👉 CONSTRUCTOR OVERLOADING + this()
    ----------------------------------------------------
    ✔ this() → calls same class constructor
    ✔ must be FIRST statement

    FLOW:
    this() → another constructor → super()
    */
    Car(String model) {
        this("AUDI", 1999, "XYZ", 100000);
        this.model = model;
        System.out.println("Car: Overloaded Constructor Called");
    }

    void showDetails() {
        System.out.println("Brand: " + brand + ", Year: " + year +
                ", Model: " + model + ", Price: " + price);
    }
}


// -----------------------------------------------------------

// 3️⃣ PRIVATE CONSTRUCTOR (SINGLETON)
/*
========================================================
        PRIVATE CONSTRUCTOR
========================================================

👉 Used to restrict object creation

✔ Common use:
   → Singleton Design Pattern

✔ Only one instance allowed
*/
class DatabaseConnection {

    private static DatabaseConnection instance;

    private DatabaseConnection() {
        System.out.println("Private Constructor Called");
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}


// -----------------------------------------------------------

// 🌟 MAIN CLASS
public class Main {

    public static void main(String[] args) {

        System.out.println("=== No-Arg Constructor ===");
        Vehicle v1 = new Vehicle();

        System.out.println("\n=== Parameterized Constructor ===");
        Vehicle v2 = new Vehicle("Toyota", 2022);

        System.out.println("\n=== Car No-Arg ===");
        Car c1 = new Car();
        c1.showDetails();

        System.out.println("\n=== Car Parameterized ===");
        Car c2 = new Car("Honda", 2024, "Civic", 25000);
        c2.showDetails();

        System.out.println("\n=== Constructor Overloading ===");
        Car c3 = new Car("Swift");
        c3.showDetails();

        System.out.println("\n=== Singleton ===");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        System.out.println("Same instance? " + (db1 == db2));
    }
}