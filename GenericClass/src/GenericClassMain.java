// ✅ Full Generics Concepts in ONE File
// ------------------------------------------------------
// Covers:
// 1. Generic Class
// 2. Generic Subclass
// 3. Multiple Type Parameters
// 4. Generic Method
// 5. Raw Type
// 6. Bounded Generics (extends & super)
// 7. Wildcards (Upper, Lower, Unbounded)
// 8. Type Erasure (concept explained in comment)

import java.util.*;

class Box<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public void showType() {
        System.out.println("Type: " + value.getClass().getName());
    }
}

// 🔹 Non-Generic Subclass — fixes type to Integer
class IntegerBox extends Box<Integer> { }

// 🔹 Generic Subclass — still generic
class ChildBox<T> extends Box<T> { }

// 🔹 Multiple Type Parameters Example
class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public void showPair() {
        System.out.println("Pair: " + key + " = " + value);
    }
}

// 🔹 Generic Method Example
class Utility {
    public static <T> void printArray(T[] arr) {   //can be static or non-static, there is no fixed rule
        System.out.println("Generic method printing array:");
        for (T element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}

// 🔹 Bounded Generics Example — upper bound
class MathBox<T extends Number> {
    // 'T extends Number' ka matlab hai:
    // T sirf Number class ya uske subclasses ho sakte hain,
    // jaise Integer, Double, Float, Long, Short, Byte, BigDecimal, BigInteger, etc.
    // (⚠️ Primitive types jaise int, float allowed nahi hote — sirf unke wrapper classes)

    private T num;

    public MathBox(T num) {
        this.num = num;
    }

    public void showDoubleValue() {
        System.out.println("Double value: " + num.doubleValue());
    }
}

// 🔹 Wildcard Examples
class WildcardDemo {
    // Upper Bound — accepts Number and subclasses
    public static void showNumbers(List<? extends Number> list) {
        System.out.println("Upper bounded list:");
        for (Number n : list) System.out.println(n);
    }

    // Lower Bound — accepts Integer and superclasses
    public static void addIntegers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
        System.out.println("Lower bounded list: " + list);
    }

    // Unbounded — works for any type
    public static void printAnything(List<?> list) {
        System.out.println("Unbounded list:");
        for (Object obj : list) System.out.println(obj);
    }

    //It can be multibound like:- <T extends ParentClass & Interface1 & Interface2>
}

public class GenericClassMain {
    public static void main(String[] args) {

        // -------------------------------------------------
        // 1️⃣ Generic Class Example
        System.out.println("\n--- Generic Class ---");
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello Generics!");
        System.out.println(stringBox.get());
        stringBox.showType();

        // -------------------------------------------------
        // 2️⃣ Non-Generic & Generic Subclass Example
        System.out.println("\n--- Generic Inheritance ---");
        IntegerBox ib = new IntegerBox();
        ib.set(99);
        System.out.println("IntegerBox value: " + ib.get());

        ChildBox<Double> cb = new ChildBox<>();
        cb.set(5.5);
        System.out.println("ChildBox value: " + cb.get());

        // -------------------------------------------------
        // 3️⃣ Multiple Type Parameters Example
        System.out.println("\n--- Multiple Type Parameters ---");
        Pair<String, Integer> p = new Pair<>("Age", 25);
        p.showPair();

        // -------------------------------------------------
        // 4️⃣ Generic Method Example
        System.out.println("\n--- Generic Method ---");
        String[] names = {"Rahul", "Amit", "Neha"};
        Integer[] nums = {1, 2, 3};
        Utility.printArray(names);
        Utility.printArray(nums);

        // -------------------------------------------------
        // 5️⃣ Raw Type Example
        System.out.println("\n--- Raw Type ---");
        Box rawBox = new Box(); // ❌ Not recommended
        rawBox.set("Hello Raw");
        System.out.println("Raw type value: " + rawBox.get());

        // -------------------------------------------------
        // 6️⃣ Bounded Generics Example (extends)
        System.out.println("\n--- Bounded Generics (extends) ---");
        MathBox<Integer> m1 = new MathBox<>(10);
        MathBox<Double> m2 = new MathBox<>(10.5);
        m1.showDoubleValue();
        m2.showDoubleValue();

        // -------------------------------------------------
        // 7️⃣ Wildcards Example
        System.out.println("\n--- Wildcards ---");
        List<Integer> intList = Arrays.asList(1, 2, 3);
        List<Double> doubleList = Arrays.asList(1.5, 2.5, 3.5);
        List<Object> objList = new ArrayList<>();

        WildcardDemo.showNumbers(intList);     // Upper bound
        WildcardDemo.showNumbers(doubleList);
        WildcardDemo.addIntegers(objList);     // Lower bound
        WildcardDemo.printAnything(intList);   // Unbounded

        // -------------------------------------------------
        // 8️⃣ Type Erasure (Concept)
        System.out.println("\n--- Type Erasure (Concept) ---");
        System.out.println("""
            ⚙️ NOTE:
            - Generics exist only at compile-time for type safety.
            - At runtime, Java erases all generic type info.
            - So Box<T> becomes Box<Object> in bytecode.
        """);
    }
}











/*
* Generic Class Erasure — Short Notes
🔹 Definition:

Type Erasure = Java compiler compile-time par type check karta hai,
aur runtime par generic type info (<T>) hata deta hai.

🧠 1️⃣ No Bound Case

If no bound → replaced by Object.

class Box<T> {
    T value;
}

➡ After erasure:

class Box {
    Object value;
}


🧾 Means: <T> becomes Object.

⚙️ 2️⃣ With Upper Bound

If T extends Number → replaced by Number.

class MathBox<T extends Number> {
    T num;
}

➡ After erasure:

class MathBox {
    Number num;
}


🧾 Means: <T> replaced by its first bound.

🧮 3️⃣ Generic Method Erasure
class Util {
    public static <T> void print(T val) {
        System.out.println(val);
    }
}

➡ After erasure:

class Util {
    public static void print(Object val) {
        System.out.println(val);
    }
}


🧾 Means: <T> → Object.
*
* */