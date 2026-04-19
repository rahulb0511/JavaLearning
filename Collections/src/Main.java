import java.util.*;

/*
============================================================
📘 JAVA COLLECTIONS FRAMEWORK — CONCEPT + CODING NOTES
(STRICTLY based on provided PDF)
============================================================

------------------------------------------------------------
1️⃣ What is Java Collections Framework?
------------------------------------------------------------
- Introduced in Java 1.2
- Present in java.util package
- Used to store & manipulate group of objects
- Provides common architecture

Before JCF:
- Array, Vector, Hashtable
Problems:
- No common interface
- Different methods
- Difficult to remember & maintain
*/


/*
------------------------------------------------------------
2️⃣ Java Collections Framework Hierarchy
------------------------------------------------------------

Iterable
   |
Collection
 |     |      |
List  Set   Queue

NOTE:
❗ Map is NOT a child of Collection

Map Hierarchy:
Map
 |-- HashMap
 |-- LinkedHashMap
 |-- Hashtable
 |
SortedMap
 |
TreeMap
*/


/*
------------------------------------------------------------
3️⃣ Iterable Interface
------------------------------------------------------------
- Used to traverse collection
- foreach loop internally uses iterator()
*/

class IterableDemo {
    static void run() {
        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add(3);
        values.add(4);

        // Iterator traversal
        Iterator<Integer> it = values.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // foreach traversal (internally iterator)
        for (int v : values) {
            System.out.println(v);
        }
    }
}


/*
------------------------------------------------------------
4️⃣ Collection Interface
------------------------------------------------------------
- Represents group of objects
- Parent of List, Set, Queue
- Most common methods implemented by ArrayList, Stack, LinkedList
*/

class CollectionDemo {
    static void run() {
        Collection<Integer> col = new ArrayList<>();

        col.add(10);
        col.add(20);
        col.add(30);

        System.out.println("Size: " + col.size());
        System.out.println("Is Empty: " + col.isEmpty());
        System.out.println("Contains 20: " + col.contains(20));

        col.remove(20); // remove object
        System.out.println("Contains 20 after remove: " + col.contains(20));

        col.clear();
        System.out.println("Is Empty after clear: " + col.isEmpty());
    }
}


/*
------------------------------------------------------------
5️⃣ Collection vs Collections
------------------------------------------------------------

Collection:
- Interface
- Part of Collection Framework

Collections:
- Utility class
- Provides static methods like sort, reverse, min, max
*/

class CollectionVsCollectionsDemo {
    static void run() {
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(2);

        Collections.sort(list);
        System.out.println("Sorted: " + list);

        Collections.reverse(list);
        System.out.println("Reversed: " + list);

        System.out.println("Max: " + Collections.max(list));
        System.out.println("Min: " + Collections.min(list));
    }
}


/*
------------------------------------------------------------
6️⃣ Queue Interface
------------------------------------------------------------
- Child of Collection
- Generally follows FIFO
- Exception: PriorityQueue

IMPORTANT METHOD DIFFERENCE (INTERVIEW FAVORITE):

add()     -> exception if fails
offer()   -> false if fails
poll()    -> null if empty
remove()  -> exception if empty
peek()    -> null if empty
element() -> exception if empty
*/

class QueueDemo {
    static void run() {
        Queue<Integer> q = new LinkedList<>();

        q.offer(10);
        q.offer(20);

        System.out.println("Peek: " + q.peek());
        System.out.println("Poll: " + q.poll());
        System.out.println("Poll: " + q.poll());
        System.out.println("Poll on empty: " + q.poll()); // null
    }
}


/*
------------------------------------------------------------
7️⃣ PriorityQueue
------------------------------------------------------------
- Heap based
- Default: Min Heap
- Custom Comparator: Max Heap

Time Complexity:
add / offer  -> O(log n)
peek         -> O(1)
poll         -> O(log n)
remove(any)  -> O(n)
*/

class PriorityQueueDemo {
    static void run() {

        // Min Priority Queue
        PriorityQueue<Integer> minPQ = new PriorityQueue<>();
        minPQ.add(5);
        minPQ.add(1);
        minPQ.add(8);
        minPQ.add(2);

        System.out.println("Min Priority Queue:");
        while (!minPQ.isEmpty()) {
            System.out.println(minPQ.poll());
        }

        // Max Priority Queue
        PriorityQueue<Integer> maxPQ =
                new PriorityQueue<>((a, b) -> b - a);

        maxPQ.add(5);
        maxPQ.add(1);
        maxPQ.add(8);
        maxPQ.add(2);

        System.out.println("Max Priority Queue:");
        while (!maxPQ.isEmpty()) {
            System.out.println(maxPQ.poll());
        }
    }
}


/*
------------------------------------------------------------
8️⃣ Comparator vs Comparable
------------------------------------------------------------
- Both used for sorting objects

Comparable:
- Implemented inside class
- Natural ordering
- Method: compareTo()

Comparator:
- External sorting logic
- Method: compare()
*/


/*
Primitive Sorting
*/
class PrimitiveSortDemo {
    static void run() {
        int[] arr = {6, 4, 1, 9, 2, 11};
        Arrays.sort(arr);

        for (int v : arr) {
            System.out.println(v);
        }
    }
}


/*
Object Sorting using Comparable
*/
class Car implements Comparable<Car> {
    String carName;
    String carType;

    Car(String name, String type) {
        this.carName = name;
        this.carType = type;
    }

    // Natural ordering
    @Override
    public int compareTo(Car o) {
        return this.carName.compareTo(o.carName);
    }
}

class ComparableDemo {
    static void run() {
        Car[] cars = {
                new Car("SUV", "petrol"),
                new Car("Sedan", "diesel"),
                new Car("Hatchback", "cng")
        };

        Arrays.sort(cars);

        for (Car c : cars) {
            System.out.println(c.carName + " " + c.carType);
        }
    }
}


/*
Object Sorting using Comparator (Lambda - Java 8)
*/
class ComparatorDemo {
    static void run() {
        Car[] cars = {
                new Car("SUV", "petrol"),
                new Car("Sedan", "diesel"),
                new Car("Hatchback", "cng")
        };

        Arrays.sort(cars,
                (c1, c2) -> c2.carType.compareTo(c1.carType));

        for (Car c : cars) {
            System.out.println(c.carName + " " + c.carType);
        }
    }
}


/*
------------------------------------------------------------
🌟 MAIN DRIVER CLASS
------------------------------------------------------------
*/
public class Main {
    public static void main(String[] args) {

        System.out.println("=== Iterable ===");
        IterableDemo.run();

        System.out.println("\n=== Collection ===");
        CollectionDemo.run();

        System.out.println("\n=== Collection vs Collections ===");
        CollectionVsCollectionsDemo.run();

        System.out.println("\n=== Queue ===");
        QueueDemo.run();

        System.out.println("\n=== PriorityQueue ===");
        PriorityQueueDemo.run();

        System.out.println("\n=== Primitive Sorting ===");
        PrimitiveSortDemo.run();

        System.out.println("\n=== Comparable ===");
        ComparableDemo.run();

        System.out.println("\n=== Comparator ===");
        ComparatorDemo.run();
    }
}
