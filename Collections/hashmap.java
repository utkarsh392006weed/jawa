import java.util.HashMap;
import java.util.Map;

public class hashmap {
    public static void main(String[] args) {
        // Create a HashMap
        HashMap<String, Integer> map = new HashMap<>();

        // put()
        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Mango", 30);
        map.put("Apple", 40); // Overwrites old value
        System.out.println("HashMap: " + map);

        // putIfAbsent()
        map.putIfAbsent("Grapes", 25);
        map.putIfAbsent("Apple", 50); // Will NOT update

        System.out.println("HashMap: " + map);

        // get()
        System.out.println("Value for 'Mango': " + map.get("Mango"));

        // getOrDefault()
        System.out.println("Value for 'Kiwi': " + map.getOrDefault("Kiwi", 0));

        // containsKey & containsValue
        System.out.println("Contains 'Banana'? " + map.containsKey("Banana"));
        System.out.println("Contains value 25? " + map.containsValue(25));

        // remove()
        map.remove("Banana");
        System.out.println("After removing Banana: " + map);

        // replace()
        map.replace("Apple", 50);
        System.out.println("After replacing Apple: " + map);

        // size() & isEmpty()
        System.out.println("Size: " + map.size());
        System.out.println("Is empty? " + map.isEmpty());

        // keySet()
        System.out.println("Keys: " + map.keySet());

        // values()
        System.out.println("Values: " + map.values());

        // entrySet()
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }

        // clear()
        map.clear();
        System.out.println("After clear: " + map);
    }
}
