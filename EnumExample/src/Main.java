// File: EnumExamples.java
// ✅ This file covers all Enum concepts with Hinglish comments

// 1️⃣ NORMAL ENUM
// Ye enum sirf constants hold karta hai (fixed set of values)
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;
}

// 2️⃣ ENUM WITH CUSTOM VALUES
// Har constant ek object hota hai jisme apne variable store ho sakte hain
enum Status {
    SUCCESS(200),
    ERROR(404),
    LOADING(102);

    // Ye variable har constant ke object me apna-apna value store karega
    private int code;

    // Constructor tab call hota hai jab enum ke constants create hote hain
    // Constructor ko "private" likhne ki zarurat nahi, by default private hota hi hai
    Status(int code) {
        this.code = code;
    }

    // Getter method jo constant ka 'code' return karega
    public int getCode() {
        return code;
    }

    // Static method (poore class ke liye common)
    // Ye har constant ka naam aur code print karega
    public static void printAllCodes() {
        for (Status s : Status.values()) {
            System.out.println(s + " -> " + s.getCode());
        }
    }
}

// 3️⃣ ENUM WITH ABSTRACT METHOD
// Abstract method har constant apne tareeke se implement karega
enum DayType {
    WEEKDAY {
        void message() {
            System.out.println("Work hard! It’s a weekday.");
        }
    },
    WEEKEND {
        void message() {
            System.out.println("Relax! It’s the weekend 😎");
        }
    };

    // Abstract method jise har constant override karega
    abstract void message();
}

// 4️⃣ ENUM IMPLEMENTING INTERFACE
// Enum normal class ki tarah interface implement kar sakta hai
//Remember:- Enum kisi bhi class ko extend ni kr skta, but interface implement kr skta hai.
interface Printable {
    void print();
}

enum Color implements Printable {
    RED, GREEN, BLUE;

    // Interface method ka implementation
    public void print() {
        // 'this.name()' constant ka naam return karta hai (e.g., RED)
        System.out.println(this.name().toLowerCase());
    }
}

// 5️⃣ ENUM WITH METHOD OVERRIDE (specific constant ke liye)
// Har constant apni alag method behavior define kar sakta hai
enum Mood {
    HAPPY {
        void express() {
            System.out.println("😊 Smile more!");
        }
    },
    SAD {
        void express() {
            System.out.println("😢 Take some rest!");
        }
    },
    NORMAL; // Ye default method use karega niche wala

    // Default method (agar koi constant override nahi kare to ye chalega)
    void express() {
        System.out.println("🙂 Stay balanced!");
    }
}

// 🌟 MAIN CLASS — sab enums ko test karne ke liye
public class Main {
    public static void main(String[] args) {

        // 🟩 NORMAL ENUM USAGE
        System.out.println("=== Normal Enum ===");
        for (Day d : Day.values()) {
            // 'ordinal()' constant ka index number deta hai (0 se start hota hai)
            System.out.println(d + " -> ordinal: " + d.ordinal());
        }

        // 🟩 ENUM WITH CUSTOM VALUES
        System.out.println("\n=== Enum with Custom Values ===");
        // Static method call jo saare codes print karega
        Status.printAllCodes();

        // Ek particular constant ka code nikalna
        System.out.println("Code for SUCCESS: " + Status.SUCCESS.getCode());

        // 'valueOf' se string ke naam se constant lana
        Status s = Status.valueOf("ERROR");
        System.out.println("Fetched Enum using valueOf: " + s.name());

        // 🟩 ENUM WITH ABSTRACT METHOD
        System.out.println("\n=== Enum with Abstract Method ===");
        // Har constant apna version of 'message()' run karega
        DayType.WEEKDAY.message();
        DayType.WEEKEND.message();

        // 🟩 ENUM IMPLEMENTING INTERFACE
        System.out.println("\n=== Enum implementing Interface ===");
        for (Color c : Color.values()) {
            c.print(); // interface ka method call
        }

        // 🟩 ENUM WITH METHOD OVERRIDE (specific constant)
        System.out.println("\n=== Enum with Method Override ===");
        for (Mood m : Mood.values()) {
            System.out.print(m + ": ");
            m.express(); // har constant apna message print karega
        }
    }
}
