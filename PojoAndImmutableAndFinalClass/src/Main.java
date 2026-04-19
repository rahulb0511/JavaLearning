// File: POJO_Immutable_Final_Examples.java
// ✅ Covers POJO Class, Immutable Class, and Final Class with detailed Hinglish comments

import java.util.*; // ✅ imports List, ArrayList, etc.

// 1️⃣ POJO CLASS (Plain Old Java Object)
class Employee {
    // ✅ Simple variables (Private: encapsulation), it can be private or anything but that is not a good design practise
    private int id;
    private String name;
    private double salary;

    // ✅ Default constructor
    public Employee() {}

    // ✅ Parameterized constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // ✅ Getters and Setters (public)
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // ✅ Simple display method
    public void display() {
        System.out.println("Employee -> ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }

    // ⚙️ POJO ka main purpose:
    //  - Simple object representation
    //  - No business logic
    //  - Easy to serialize / map with DB / JSON etc.
    //  - Used in Spring Boot, APIs etc.
}

// 3️⃣ FINAL CLASS
// Final class ka matlab — is class ko koi inherit nahi kar sakta, bss inherit ni kr skta
//object bna skte h iska bejhijhak and public private sare method ho skte hai.
final class Utility {
    // ✅ Static method — common utility function.
    public static void printMessage() {
        System.out.println("Utility class: Final class cannot be inherited.");
    }

    // ⚙️ Reason for Final Class:
    // - Security aur consistency ke liye
    // - Kisi ko logic override karne se rokta hai
    // - Example: java.lang.String is final
}

// ❌ This would cause error because Utility is final:
// class ChildUtility extends Utility {} // ERROR: cannot inherit from final Utility



// 2️⃣ IMMUTABLE CLASS
// Immutable class → jiska object banne ke baad change nahi ho sakta
final class Student {
    // ✅ All fields are final
    private final String name;
    private final int rollNo;
    private final List<String> subjects; // mutable type (handle carefully)

    // ✅ Parameterized constructor — initialize only once
    public Student(String name, int rollNo, List<String> subjects) {
        this.name = name;
        this.rollNo = rollNo;
        // ✅ Defensive copy — taaki original list modify hone par ye affect na ho
        this.subjects = new ArrayList<>(subjects);
    }

    // ✅ No setters — object modify nahi ho sakta
    public String getName() {
        return name;
    }

    public int getRollNo() { return rollNo; }

    // ✅ Return copy instead of original — taaki caller list ko modify na kar sake
    public List<String> getSubjects() {
        return new ArrayList<>(subjects);   //isliye kyunki reference pass ho jayega direct bhj denge to which can be changed via obj.
    }

    public void display() {
        System.out.println("Student -> Name: " + name + ", RollNo: " + rollNo + ", Subjects: " + subjects);
    }

    // ⚙️ Immutable class ke rules:
    // 1. Class ko final banao (taaki koi inherit karke badal na sake)
    // 2. All fields final banao
    // 3. Setters mat likho, only getters
    // 4. Mutable object (like List, Date) ke copy return karo
}

// 🌟 MAIN CLASS TO TEST ALL THREE
public class Main {
    public static void main(String[] args) {

        System.out.println("=== POJO CLASS EXAMPLE ===");
        Employee e1 = new Employee(1, "Rahul", 75000.0);
        e1.display();
        e1.setSalary(80000.0); // Setter se value change kar sakte ho
        e1.display();

        System.out.println("\n=== IMMUTABLE CLASS EXAMPLE ===");
        List<String> list = new ArrayList<>();
        list.add("Math");
        list.add("Physics");

        Student s1 = new Student("Amit", 101, list);
        s1.display();

        // Try modifying original list
        list.add("Chemistry"); // won't affect s1
        System.out.println("After modifying original list: " + s1.getSubjects());

        // Try modifying returned list
        s1.getSubjects().add("Biology"); // ye bhi affect nahi karega
        System.out.println("After modifying returned list: " + s1.getSubjects());

        System.out.println("\n=== FINAL CLASS EXAMPLE ===");
        Utility.printMessage();
    }
}
