//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Kripya niche commented code padhe");
    }
}


/*
* 👉 What is Java?
- Platform Independent Language
- Supports OOPS
- Portability (WORA → Write Once Run Anywhere)

👉 Java Flow:
Java Code → Compiler → Bytecode → JVM → Machine Code → Output

👉 3 Main Components:
1. JVM (Java Virtual Machine)
2. JRE (Java Runtime Environment)
3. JDK (Java Development Kit)

-----------------------------------

👉 JVM:
- Abstract machine (physically exist nahi karta)
- Input: Bytecode
- Output: Machine Code
- Platform dependent hota hai
- JIT (Just-In-Time Compiler) use karta hai for fast execution

-----------------------------------

👉 JRE:
- JVM + Class Libraries
- Java program run kar sakte ho
- Code likh nahi sakte

-----------------------------------

👉 JDK:
- JRE + Compiler + Debugger + Tools
- Code likhne ke liye required
- javac compiler hota hai

-----------------------------------

👉 Important Point:
- JVM, JRE, JDK → platform dependent
- Bytecode → platform independent

-----------------------------------

👉 Java Editions:
- JSE → Core Java
- JEE → Enterprise (Servlets, JSP, APIs)
- JME → Mobile apps


*
*

**** Ek Java file me only 1 hi public class kyu allowed hoti hai? ****
* 👉 Java compiler ko exact entry point chahiye hota hai

👉 Rule:
File name = Public class name

Example:
public class A → file name = A.java

👉 Agar multiple public classes hongi:
- Compiler confuse ho jayega
- Kaunsi class load kare? (entry ambiguity)
*
*
*
👉 main method kisi bhi class me ho sakta hai, but class accessible honi chahiye JVM ko,
* so for that, for conventional purpose, we only put main method inside public class
* 👉 JVM call karega sirf → public static void main(String[] args)
*
*
* agar File A, File B pe dependent hai:- to bss B ko compile kro, A apne aap compile ho jayega
* Run:- javac B.java, Compiler automatically A.java bhi compile kar dega (because dependency hai)
*
* */