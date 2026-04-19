// File: SingletonExamplesFull.java
// ✅ All types of Singleton Implementations in Java
// 💬 Each with explanation + problems + solutions (Hinglish comments)


// 1️⃣ EAGER INITIALIZATION SINGLETON
class EagerSingleton {
    // ✅ Object yahin par create ho gaya (jab class load hoti hai tabhi)
    private static final EagerSingleton instance = new EagerSingleton();

    // Private constructor — taaki koi bahar se object na bana sake
    private EagerSingleton() {
        System.out.println("Eager Singleton object created");
    }

    // ✅ Public method to return the same single object
    public static EagerSingleton getInstance() {
        return instance;
    }

    // ⚠️ Problem:
    // Object tabhi create ho jaata hai jab class load hoti hai,
    // chahe use ki zarurat ho ya na ho → memory waste.
}


// 2️⃣ LAZY INITIALIZATION SINGLETON
class LazySingleton {
    // Object abhi tak create nahi hua
    private static LazySingleton instance;

    private LazySingleton() {
        System.out.println("Lazy Singleton object created");
    }

    // ✅ Object tabhi banega jab pehli baar method call hogi
    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }

    // ⚠️ Problem:
    // Agar do threads ek sath call karte hain aur dono ko null milta hai,
    // to dono apna apna object bana lenge → NOT THREAD SAFE ❌
}


// 3️⃣ SYNCHRONIZED METHOD SINGLETON
class SynchronizedSingleton {
    private static SynchronizedSingleton instance;

    private SynchronizedSingleton() {
        System.out.println("Synchronized Singleton object created");
    }

    // ✅ Thread-safe banane ke liye synchronized keyword lagaya
    public static synchronized SynchronizedSingleton getInstance() {
        if (instance == null) {
            instance = new SynchronizedSingleton();
        }
        return instance;
    }

    // ⚠️ Problem:
    // Har baar method call par lock lagta hai → slow performance 🐢
    // Even when object already created, fir bhi lock lagta hai.
}


// 4️⃣ DOUBLE CHECKED LOCKING SINGLETON
class DoubleCheckedLockSingleton {
    // ✅ 'volatile' ensures visibility across threads (no cache issues)
    private static volatile DoubleCheckedLockSingleton instance;

    private DoubleCheckedLockSingleton() {
        System.out.println("Double Checked Lock Singleton object created");
    }

    public static DoubleCheckedLockSingleton getInstance() {
        // Pehla check (for performance)
        if (instance == null) {
            synchronized (DoubleCheckedLockSingleton.class) {
                // Dusra check (for thread safety)
                if (instance == null) {
                    instance = new DoubleCheckedLockSingleton();
                }
            }
        }
        return instance;
    }

    // ✅ Advantage:
    // Fast + Thread safe both.

    // ⚠️ Problem (old JVMs me):
    // Bina volatile ke memory synchronization issue aata tha,
    // object cache me create hota tha memory me nahi → dusra thread duplicate object bana leta.
    // Ab volatile ke use se ye issue solve ho gaya hai.
}


// 5️⃣ BILL PUGH SINGLETON (Best Practical Approach)
class BillPughSingleton {
    private BillPughSingleton() {
        System.out.println("Bill Pugh Singleton object created");
    }

    // ✅ Static inner class — ye class tab load hoti hai jab getInstance() call hota hai
    private static class Helper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance() {
        return Helper.INSTANCE;
    }

    // ✅ Advantages:
    // - Thread-safe (class loader ensures)
    // - Lazy initialization (object tabhi banta hai jab zarurat ho)
    // - No synchronized overhead
    // ⚡ Recommended for most real-world use cases
}


/*
* 🔥 5️⃣ Volatile Keyword (IMPORTANT)
private static volatile Singleton instance;
💡 Meaning
Har thread ko latest value milegi
No CPU caching issue
⚠️ Problem Without volatile
instance = new Object();

Steps internally:

Memory allocate
Initialize object
Assign reference

❌ JVM reorder kar sakta hai:

Memory allocate
Assign reference
Initialize

👉 Dusra thread ko half-created object mil sakta hai

✅ Volatile kya fix karta hai?
❌ Instruction reordering ko rokta hai
✅ Visibility ensure karta hai
✅ Har thread ko correct object milta hai
🧾 Interview Points
volatile ensures:
Visibility ✔️
No caching ✔️
No reordering ✔️
*
*
* */


// 🌟 MAIN CLASS TO TEST ALL SINGLETON TYPES
public class Main {
    public static void main(String[] args) {

        System.out.println("\n=== Eager Initialization ===");
        EagerSingleton s1 = EagerSingleton.getInstance();
        EagerSingleton s2 = EagerSingleton.getInstance();
        System.out.println("Same object? " + (s1 == s2)); // ✅ true

        System.out.println("\n=== Lazy Initialization ===");
        LazySingleton l1 = LazySingleton.getInstance();
        LazySingleton l2 = LazySingleton.getInstance();
        System.out.println("Same object? " + (l1 == l2)); // ✅ true (but not thread safe)

        System.out.println("\n=== Synchronized Singleton ===");
        SynchronizedSingleton sync1 = SynchronizedSingleton.getInstance();
        SynchronizedSingleton sync2 = SynchronizedSingleton.getInstance();
        System.out.println("Same object? " + (sync1 == sync2)); // ✅ true

        System.out.println("\n=== Double Checked Lock Singleton ===");
        DoubleCheckedLockSingleton d1 = DoubleCheckedLockSingleton.getInstance();
        DoubleCheckedLockSingleton d2 = DoubleCheckedLockSingleton.getInstance();
        System.out.println("Same object? " + (d1 == d2)); // ✅ true

        System.out.println("\n=== Bill Pugh Singleton ===");
        BillPughSingleton b1 = BillPughSingleton.getInstance();
        BillPughSingleton b2 = BillPughSingleton.getInstance();
        System.out.println("Same object? " + (b1 == b2)); // ✅ true
    }
}
