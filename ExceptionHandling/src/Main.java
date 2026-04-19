/*
============================================================
        🚨 JAVA EXCEPTION HANDLING - COMPLETE NOTES
============================================================

👉 Exception = Runtime error that disrupts normal flow

------------------------------------------------------------
        TYPES OF EXCEPTIONS
------------------------------------------------------------

1. Checked Exception (Compile time)
   ✔ Must handle or declare (throws)
   ✔ Example: IOException, ClassNotFoundException

2. Unchecked Exception (Runtime)
   ✔ Not mandatory to handle
   ✔ Example: ArithmeticException, NullPointerException

------------------------------------------------------------
        KEY KEYWORDS
------------------------------------------------------------

try      → risky code
catch    → handle exception
finally  → always executes
throw    → manually throw exception
throws   → declare exception

------------------------------------------------------------
        INTERVIEW GOLD
------------------------------------------------------------

✔ Java me exception hierarchy:
    Object → Throwable → Exception / Error

✔ Error → JVM level (OutOfMemory) → usually not handled

✔ Exception → handleable

============================================================
*/

/*

## ⚡ Errors vs Exceptions in Java (Simple English)

### 🔑 Key Differences

| Feature            | **Error**             | **Exception**                         |
        | ------------------ | --------------------- | ------------------------------------- |
        | **Origin**         | Comes from system/JVM | Comes from program code or user input |
        | **Recoverability** | ❌ Cannot be recovered | ✅ Can be handled                      |
        | **Handling**       | Should NOT be caught  | Can be handled using try-catch        |
        | **Type**           | Always unchecked      | Checked + Unchecked                   |

        ---

        ## 🧠 Core Concepts

### 💥 Errors

Errors are **serious problems** that a program cannot fix.

👉 You should NOT try to handle them.

**Examples:**

        * `OutOfMemoryError` → No memory left
* `StackOverflowError` → Too many method calls
* `NoClassDefFoundError` → Class not found

📌 **Note:**
If an error happens, the program usually stops.

---

        ### ⚠️ Exceptions

Exceptions are **problems that can happen during execution**, but we can handle them.

👉 We use try-catch to handle them.

**Examples:**

        * `IOException` → File/network issue
* `NullPointerException` → Using null object
* `ArithmeticException` → Divide by zero

📌 **Note:**
Handling exceptions helps program continue running.

---

        ## 🎯 Final Line

* **Error = Cannot handle ❌**
        * **Exception = Can handle ✅**

        👉 Short interview line:

        > Errors are serious system problems, while exceptions are manageable problems in code.

*/


public class Main {

    public static void main(String[] args) {

        exceptionFlowDemo();
        runtimeExceptionDemo();
        checkedExceptionDemo();
        tryCatchDemo();
        catchOrderDemo();
        multiCatchDemo();
        finallyDemo();
        throwDemo();
        customExceptionDemo();
        avoidExceptionDemo();
    }

    /*
    ============================================================
    1️⃣ EXCEPTION PROPAGATION
    ============================================================

    👉 Exception top call stack tak propagate hoti hai
    👉 Agar handle nahi hui → program crash

    Flow:
    method3 → method2 → method1 → main
    */
    static void exceptionFlowDemo() {
        System.out.println("\n=== Exception Flow ===");
        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Handled at top level");
        }
    }

    static void method1() { method2(); }
    static void method2() { method3(); }
    static void method3() {
        int a = 5 / 0; // crash here
    }


    /*
    ============================================================
    2️⃣ RUNTIME EXCEPTION
    ============================================================

    👉 Happens at runtime
    👉 Not compulsory to handle
    */
    static void runtimeExceptionDemo() {
        System.out.println("\n=== Runtime Exception ===");
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Runtime exception handled");
        }
    }


    /*
    ============================================================
    3️⃣ CHECKED EXCEPTION
    ============================================================

    👉 Must handle OR declare using throws
    */
    static void checkedExceptionDemo() {
        System.out.println("\n=== Checked Exception ===");
        try {
            checkedMethod();
        } catch (ClassNotFoundException e) {
            System.out.println("Checked exception handled");
        }
    }

    static void checkedMethod() throws ClassNotFoundException {
        throw new ClassNotFoundException();
    }


    /*
    ============================================================
    4️⃣ TRY / CATCH
    ============================================================

    👉 Code jo crash kar sakta hai → try
    👉 Handle → catch
    */
    static void tryCatchDemo() {
        System.out.println("\n=== Try Catch ===");
        try {
            checkedMethod();
        } catch (ClassNotFoundException e) {
            System.out.println("Handled safely");
        }
    }


    /*
    ============================================================
    5️⃣ CATCH ORDER RULE (VERY IMPORTANT)
    ============================================================

    👉 Specific → Generic

    ❌ Wrong:
        catch(Exception)
        catch(ArithmeticException)

    ✔ Correct:
        catch(ArithmeticException)
        catch(Exception)
    */
    static void catchOrderDemo() {
        System.out.println("\n=== Catch Order ===");
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Specific catch");
        } catch (Exception e) {
            System.out.println("Generic catch");
        }
    }


    /*
    ============================================================
    6️⃣ MULTI CATCH
    ============================================================

    👉 Multiple exceptions in one catch
    */
    static void multiCatchDemo() {
        System.out.println("\n=== Multi Catch ===");
        try {
            throw new ClassNotFoundException();
        } catch (ClassNotFoundException | RuntimeException e) {
            System.out.println("Handled multiple exceptions");
        }
    }


    /*
    ============================================================
    7️⃣ FINALLY BLOCK
    ============================================================

    👉 Always executes (even if exception occurs)

    Use cases:
    ✔ Close DB connection
    ✔ File closing
    */
    static void finallyDemo() {
        System.out.println("\n=== Finally ===");
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception caught");
        } finally {
            System.out.println("Finally always runs");
        }
    }


    /*
    ============================================================
    8️⃣ THROW KEYWORD
    ============================================================

    👉 Manually throw exception
    */
    static void throwDemo() {
        System.out.println("\n=== Throw ===");
        try {
            throwMethod();
        } catch (ClassNotFoundException e) {
            System.out.println("Exception thrown manually");
        }
    }

    static void throwMethod() throws ClassNotFoundException {
        throw new ClassNotFoundException();
    }


    /*
    ============================================================
    9️⃣ CUSTOM EXCEPTION
    ============================================================

    👉 User-defined exception

    Use when:
    ✔ Business rule violation
    */
    static void customExceptionDemo() {
        System.out.println("\n=== Custom Exception ===");
        try {
            customMethod();
        } catch (MyCustomException e) {
            System.out.println(e.getMessage());
        }
    }

    static void customMethod() throws MyCustomException {
        throw new MyCustomException("Custom error occurred");
    }

    static class MyCustomException extends Exception {
        MyCustomException(String msg) {
            super(msg);
        }
    }


    /*
    ============================================================
    🔟 AVOID EXCEPTION (BEST PRACTICE)
    ============================================================

    ❌ Bad → try-catch for normal flow
    ✔ Good → validate before error
    */
    static void avoidExceptionDemo() {
        System.out.println("\n=== Avoid Exception ===");
        System.out.println(divideBad(10, 0));
        System.out.println(divideGood(10, 0));
    }

    static int divideBad(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            return -1;
        }
    }

    static int divideGood(int a, int b) {
        if (b == 0) return -1; // better
        return a / b;
    }
}