import java.util.*;

/*
============================================================
📘 JAVA COLLECTIONS FRAMEWORK — COMPLETE NOTES (SINGLE FILE)
Concept + Code + Commented Notes
(STRICTLY as per BOTH PDFs)
============================================================
*/


/*
------------------------------------------------------------
9️⃣ Deque Interface  (Double Ended Queue)
------------------------------------------------------------
- Stands for Double Ended Queue
- Insertion & Removal from BOTH ends
- Child of Queue

Hierarchy:
Iterable → Collection → Queue → Deque → ArrayDeque
*/

class DequeDemo {
    static void run() {

        Deque<Integer> dq = new ArrayDeque<>();

        // Insert operations
        dq.addFirst(10);
        dq.addLast(20);
        dq.offerFirst(5);
        dq.offerLast(25);

        // Examine
        System.out.println("First: " + dq.getFirst());
        System.out.println("Last: " + dq.getLast());

        // Remove operations
        System.out.println("Removed First: " + dq.removeFirst());
        System.out.println("Removed Last: " + dq.pollLast());
    }
}


/*
Deque Method Mapping (PDF exact logic):

add()     -> addLast()
offer()   -> offerLast()
poll()    -> pollFirst()
remove()  -> removeFirst()
peek()    -> peekFirst()
element() -> getFirst()
*/


/*
------------------------------------------------------------
🔟 ArrayDeque
------------------------------------------------------------
- Concrete class
- Implements Queue + Deque
- Can be used as Stack (LIFO) & Queue (FIFO)

Time Complexity:
Insertion (Amortized): O(1)
Deletion: O(1)
Search: O(n)
Space: O(n)
*/

class ArrayDequeDemo {
    static void run() {

        // As Queue
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        System.out.println("Queue remove: " + queue.remove());

        // As Stack
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(100);
        stack.push(200);
        stack.push(300);
        System.out.println("Stack pop: " + stack.pop());
    }
}


/*
------------------------------------------------------------
1️⃣1️⃣ List Interface
------------------------------------------------------------
- Ordered collection
- Duplicate elements allowed
- Index based access

Difference: List vs Queue
- Queue → insertion/removal only at ends
- List  → insert/access anywhere using index
*/

class ListDemo {
    static void run() {

        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        list.add(1, 15); // index based insert
        System.out.println(list.get(2)); // index based access
    }
}


/*
------------------------------------------------------------
1️⃣2️⃣ ListIterator
------------------------------------------------------------
- Bi-directional traversal
- Can move forward & backward
- Can modify list while iterating
*/

class ListIteratorDemo {
    static void run() {

        List<Integer> list = new ArrayList<>();
        list.add(100);
        list.add(200);
        list.add(300);

        ListIterator<Integer> it = list.listIterator();

        // Forward traversal
        while (it.hasNext()) {
            System.out.println("Next: " + it.next());
        }

        // Backward traversal
        while (it.hasPrevious()) {
            System.out.println("Previous: " + it.previous());
        }
    }
}


/*
------------------------------------------------------------
1️⃣3️⃣ ArrayList
------------------------------------------------------------
- Dynamic array
- Fast random access
- Not thread safe

Time Complexity:
Insert end: O(1)
Insert middle: O(n)
Delete: O(n)
Search: O(1)
*/

class ArrayListDemo2 {
    static void run() {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        list.remove(1); // remove by index
        System.out.println(list);
    }
}


/*
------------------------------------------------------------
1️⃣4️⃣ LinkedList
------------------------------------------------------------
- Doubly Linked List
- Implements List + Deque
- Good for frequent insert/delete

Time Complexity:
Insert start/end: O(1)
Insert middle: O(n)
Search: O(n)
*/

class LinkedListDemo {
    static void run() {

        LinkedList<Integer> list = new LinkedList<>();
        list.add(100);
        list.add(200);
        list.addFirst(50);
        list.addLast(300);

        System.out.println(list);
    }
}


/*
------------------------------------------------------------
1️⃣5️⃣ Vector
------------------------------------------------------------
- Same as ArrayList
- Thread safe (synchronized)
- Slower due to locking
*/

class VectorDemo {
    static void run() {

        Vector<Integer> v = new Vector<>();
        v.add(10);
        v.add(20);
        v.add(30);

        System.out.println(v.get(0));
    }
}


/*
------------------------------------------------------------
1️⃣6️⃣ Stack
------------------------------------------------------------
- LIFO (Last In First Out)
- Extends Vector
- Thread safe

Difference from Deque:
- Stack is thread safe
- Deque is NOT thread safe
*/

class StackDemo {
    static void run() {

        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println(stack.pop()); // 3
    }
}


/*
------------------------------------------------------------
🌟 MAIN DRIVER CLASS
------------------------------------------------------------
*/

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Deque ===");
        DequeDemo.run();

        System.out.println("\n=== ArrayDeque ===");
        ArrayDequeDemo.run();

        System.out.println("\n=== List ===");
        ListDemo.run();

        System.out.println("\n=== ListIterator ===");
        ListIteratorDemo.run();

        System.out.println("\n=== ArrayList ===");
        ArrayListDemo2.run();

        System.out.println("\n=== LinkedList ===");
        LinkedListDemo.run();

        System.out.println("\n=== Vector ===");
        VectorDemo.run();

        System.out.println("\n=== Stack ===");
        StackDemo.run();
    }
}
