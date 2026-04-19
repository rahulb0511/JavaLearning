/*
=====================================================
        🔥 OPERATORS + CONTROL FLOW (REVISION)
=====================================================

=====================================================
                OPERATORS
=====================================================

👉 Operator = action perform karta hai
👉 Operand = jispe operation hota hai

Expression = operands + operators

-----------------------------------------------------
        TYPES OF OPERATORS
-----------------------------------------------------

1. Arithmetic → + - * / %
2. Relational → == != > < >= <=
3. Logical → && || !
4. Unary → ++ -- + -
5. Assignment → = += -= *= /=
6. Bitwise → & | ^ ~
7. Shift → << >> >>>
8. Ternary → ? :
9. instanceof

=====================================================
        IMPORTANT CONCEPTS
=====================================================

✔ && short circuit → agar pehla false → second check nahi
✔ Prefix vs Postfix:
   ++a → pehle increment
   a++ → baad me increment

✔ Bitwise NOT:
   ~n = -(n + 1)

✔ Left shift → number double
✔ Right shift → number half

✔ instanceof:
   check object type

=====================================================
*/


class OperatorDemo {

    void run() {

        int a = 10, b = 3;

        // Arithmetic
        System.out.println(a + b);
        System.out.println(a % b);

        // Relational
        System.out.println(a > b);

        // Logical
        System.out.println(a > 5 && b < 5);

        // Unary
        System.out.println(++a);
        System.out.println(b--);

        // Assignment
        a += 5;

        // Bitwise
        System.out.println(5 & 3);
        System.out.println(~4); // -5

        // Shift
        System.out.println(4 << 1); // 8
        System.out.println(4 >> 1); // 2

        // Ternary
        int max = (a > b) ? a : b;
        System.out.println(max);

        // instanceof
        String s = "hello";
        System.out.println(s instanceof String);
    }
}


/*
=====================================================
        CONTROL FLOW STATEMENTS
=====================================================

👉 Flow control = program ka execution control

Types:
1. Conditional
2. Looping
3. Branching

=====================================================
        1. CONDITIONAL
=====================================================
*/
class ConditionalDemo {

    void run() {

        int x = 10;

        // IF-ELSE
        if (x > 5) {
            System.out.println("Greater");
        } else {
            System.out.println("Smaller");
        }

        // SWITCH
        int day = 2;

        switch (day) {
            case 1: System.out.println("Mon"); break;
            case 2: System.out.println("Tue"); break;
            default: System.out.println("Other");
        }
    }
}


/*
=====================================================
        2. LOOPS
=====================================================
*/
class LoopDemo {

    void run() {

        // FOR LOOP
        for (int i = 0; i < 3; i++) {
            System.out.println("For: " + i);
        }

        // WHILE
        int i = 0;
        while (i < 3) {
            System.out.println("While: " + i);
            i++;
        }

        // DO-WHILE
        int j = 0;
        do {
            System.out.println("DoWhile: " + j);
            j++;
        } while (j < 3);
    }
}


/*
=====================================================
        3. BRANCHING
=====================================================

📌 Page 2 of PDF shows:
- break → loop stop
- continue → skip iteration
*/
class BranchingDemo {

    void run() {

        // BREAK
        for (int i = 1; i <= 5; i++) {
            if (i == 3) break;
            System.out.println("Break: " + i);
        }

        // CONTINUE
        for (int i = 1; i <= 5; i++) {
            if (i == 3) continue;
            System.out.println("Continue: " + i);
        }
    }
}


/*
=====================================================
        MAIN METHOD
=====================================================
*/
public class Main {

    public static void main(String[] args) {

        System.out.println("===== OPERATORS =====");
        new OperatorDemo().run();

        System.out.println("\n===== CONTROL FLOW =====");
        new ConditionalDemo().run();
        new LoopDemo().run();
        new BranchingDemo().run();
    }
}