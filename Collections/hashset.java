import java.util.*;

public class hashset {
    public static void main(String[] args) {
        // Create a HashSet
        HashSet<String> fruits = new HashSet<>();

        // Add elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Grapes");

        // Duplicate won't be added
        fruits.add("Apple");

        System.out.println("HashSet: " + fruits);

        // Size of HashSet
        System.out.println("Size: " + fruits.size());

        // Check if element exists
        System.out.println("Contains Mango? " + fruits.contains("Mango"));

        // Remove an element
        fruits.remove("Banana");
        System.out.println("After removing Banana: " + fruits);

        // Clone the HashSet
        HashSet<String> clonedSet = (HashSet<String>) fruits.clone();
        System.out.println("Cloned HashSet: " + clonedSet);

        // Convert to array
        Object[] array = fruits.toArray();
        System.out.print("Array: ");
        for (Object o : array) {
            System.out.print(o + " ");
        }
        System.out.println();

        // Iterator
        System.out.print("Using Iterator: ");
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // isEmpty
        System.out.println("Is HashSet empty? " + fruits.isEmpty());

        // Add all from another collection
        HashSet<String> tropicalFruits = new HashSet<>();
        tropicalFruits.add("Papaya");
        tropicalFruits.add("Mango");

        fruits.addAll(tropicalFruits);
        System.out.println("After addAll(): " + fruits);

        // retainAll()
        fruits.retainAll(tropicalFruits);
        System.out.println("After retainAll(tropicalFruits): " + fruits);

        // clear
        fruits.clear();
        System.out.println("After clear(): " + fruits);
    }
}
