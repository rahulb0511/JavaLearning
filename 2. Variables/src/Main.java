/*
=====================================================
        JAVA VARIABLES - COMPLETE REVISION
=====================================================

👉 Variable = container to store value

Java is:
✔ Statically Typed → datatype required
✔ Strongly Typed → strict type rules

-----------------------------------------------------
        PRIMITIVE vs NON-PRIMITIVE
-----------------------------------------------------

PRIMITIVE:
✔ Stores actual value
✔ Fixed size
✔ Stored in stack (generally)
✔ Fast

Examples:
int, byte, short, long, float, double, char, boolean

NON-PRIMITIVE (REFERENCE):
✔ Stores reference (address), not actual object
✔ Object stored in HEAP
✔ Can be null
✔ More flexible

Examples:
String, Array, Class, Interface

=====================================================
            PRIMITIVE DATA TYPES
=====================================================

byte    → 1 byte   (-128 to 127)
short   → 2 byte
int     → 4 byte
long    → 8 byte (use L)
float   → 4 byte (use f)
double  → 8 byte
char    → 2 byte
boolean → true/false

DEFAULT VALUES:
int → 0
boolean → false

IMPORTANT:
✔ 2’s complement used
✔ float/double → precision issue

=====================================================
        TYPE CONVERSION
=====================================================

WIDENING:
int → long (auto)

NARROWING:
int → byte (manual, data loss)

PROMOTION:
byte + byte → int

=====================================================
        STRING (NON-PRIMITIVE)
=====================================================

✔ Immutable
✔ Stored in String Constant Pool

=====================================================
*/


/*
=====================================================
        PRIMITIVE DEMO
=====================================================
*/
class PrimitiveDemo {

    void run() {

        int a = 10;
        long b = a; // widening

        int big = 130;
        byte small = (byte) big; // narrowing

        byte x = 10, y = 20;
        int sum = x + y; // promotion

        System.out.println("Primitive Demo:");
        System.out.println("Sum: " + sum);
        System.out.println("Narrowing: " + small);
    }
}


/*
=====================================================
        STRING DEMO (REFERENCE TYPE)
=====================================================
*/
class StringDemo {

    void run() {

        String s1 = "hello";
        String s2 = "hello";

        // SAME reference (SCP)
        System.out.println("s1 == s2: " + (s1 == s2));

        String s3 = new String("hello");

        // DIFFERENT reference
        System.out.println("s1 == s3: " + (s1 == s3));
    }
}


/*
=====================================================
        CLASS DEMO (REFERENCE TYPE)
=====================================================
*/
class Student {
    int age;
    String name;
}

class ClassDemo {

    void run() {

        Student s1 = new Student(); // object in heap
        s1.age = 22;
        s1.name = "Rahul";

        Student s2 = s1; // reference copy

        s2.age = 30;

        // Both will print 30 (same object)
        System.out.println("s1 age: " + s1.age);
        System.out.println("s2 age: " + s2.age);
    }
}


/*
=====================================================
        ARRAY DEMO (REFERENCE TYPE)
=====================================================
*/
class ArrayDemo {

    void run() {

        int[] arr = new int[3];

        arr[0] = 10;
        arr[1] = 20;

        int[] arr2 = arr; // reference copy

        arr2[0] = 99;

        // Both affected
        System.out.println("arr[0]: " + arr[0]);
        System.out.println("arr2[0]: " + arr2[0]);
    }
}


/*
=====================================================
        INTERFACE DEMO (REFERENCE TYPE)
=====================================================
*/
interface Animal {
    void sound();
}

class Dog implements Animal {
    public void sound() {
        System.out.println("Bark");
    }

    void extra() {
        System.out.println("Extra method");
    }
}

class InterfaceDemo {

    void run() {

        Animal a = new Dog(); // reference of interface
        a.sound();

        // a.extra(); ❌ not allowed

        Dog d = new Dog();
        d.extra(); // allowed
    }
}


/*
=====================================================
        WRAPPER CLASS DEMO
=====================================================
*/
class WrapperDemo {

    void run() {

        int a = 10;

        Integer obj = a; // autoboxing
        int b = obj;     // unboxing

        System.out.println("Wrapper: " + b);
    }
}


/*
=====================================================
        STRING vs STRINGBUILDER vs STRINGBUFFER
=====================================================

STRING:
✔ Immutable (change nahi hota)
✔ Har modification → new object
❌ Slow for multiple operations

STRINGBUILDER:
✔ Mutable (change hota hai)
✔ Fast
❌ Not thread-safe

STRINGBUFFER:
✔ Mutable
✔ Thread-safe (synchronized)
❌ Slow (due to synchronization)

-----------------------------------------------------
INTERVIEW LINE:

👉 String → immutable
👉 StringBuilder → fast, non-thread-safe
👉 StringBuffer → thread-safe

=====================================================
        STRING BUILDER DEMO
=====================================================
*/
class StringBuilderDemo {

    void run() {

        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");   // modify same object
        sb.reverse();          // dlroW olleH

        System.out.println("StringBuilder: " + sb);

        // IMPORTANT:
        System.out.println("Capacity: " + sb.capacity());
    }
}

/*
class StringBuilderDemo {

    void run() {

        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");        // add
        sb.insert(5, " Java");      // insert
        sb.replace(6, 10, "C++");   // replace
        sb.delete(6, 10);           // delete
        sb.reverse();               // reverse

        sb.charAt(0);               // get char
        sb.setCharAt(0, 'X');       // set char

        sb.length();                // length
        sb.capacity();              // capacity

        sb.substring(0, 5);         // substring
        sb.toString();              // convert to String

        System.out.println(sb);
    }
}
*/
/*
=====================================================
        STRING BUFFER DEMO
=====================================================
*/
class StringBufferDemo {

    void run() {

        StringBuffer sb = new StringBuffer("Hello");

        sb.append(" Java");

        System.out.println("StringBuffer: " + sb);

        // Thread-safe example (conceptual)
        synchronized (sb) {
            sb.append(" Safe");
        }

        System.out.println("After sync: " + sb);
    }
}


/*
=====================================================
        STRING PERFORMANCE COMPARISON
=====================================================
*/
class StringPerformanceDemo {

    void run() {

        // STRING (SLOW)
        String str = "";
        for (int i = 0; i < 5; i++) {
            str += i; // new object each time
        }
        System.out.println("String: " + str);

        // STRINGBUILDER (FAST)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            sb.append(i);
        }
        System.out.println("StringBuilder: " + sb);
    }
}


/*
=====================================================
        MAIN METHOD (ENTRY POINT)
=====================================================
*/
public class Main {

    public static void main(String[] args) {

        System.out.println("===== START =====");

        new PrimitiveDemo().run();
        new StringDemo().run();
        new ClassDemo().run();
        new ArrayDemo().run();
        new InterfaceDemo().run();
        new WrapperDemo().run();
        new StringBuilderDemo().run();
        new StringBufferDemo().run();
        new StringPerformanceDemo().run();

        System.out.println("===== END =====");
    }
}