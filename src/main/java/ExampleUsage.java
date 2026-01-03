public class ExampleUsage {
    
    public static void main(String[] args) {
        System.out.println("=== LRU Cache Example Usage ===\n");
        
        System.out.println("Example 1: Basic Operations");
        System.out.println("---------------------------");
        LRUCache<String, Integer> cache = new LRUCache<>(3);
        
        cache.put("apple", 1);
        cache.put("banana", 2);
        cache.put("cherry", 3);
        
        System.out.println("Cache size: " + cache.size());
        System.out.println("Get 'apple': " + cache.get("apple"));
        System.out.println("Get 'banana': " + cache.get("banana"));
        System.out.println();
        
        System.out.println("Example 2: Eviction Behaviour");
        System.out.println("------------------------------");
        cache.put("date", 4);
        
        System.out.println("After adding 'date':");
        System.out.println("  'apple' exists: " + (cache.get("apple") != null));
        System.out.println("  'banana' exists: " + (cache.get("banana") != null));
        System.out.println("  'cherry' exists: " + (cache.get("cherry") != null));
        System.out.println("  'date' exists: " + (cache.get("date") != null));
        System.out.println();
        
        System.out.println("Example 3: Access Pattern Updates");
        System.out.println("----------------------------------");
        LRUCache<String, String> cache2 = new LRUCache<>(3);
        
        cache2.put("a", "first");
        cache2.put("b", "second");
        cache2.put("c", "third");
        cache2.get("a");
        cache2.put("d", "fourth");
        
        System.out.println("After accessing 'a' and adding 'd':");
        System.out.println("  'a' exists: " + (cache2.get("a") != null));
        System.out.println("  'b' exists: " + (cache2.get("b") != null));
        System.out.println("  'c' exists: " + (cache2.get("c") != null));
        System.out.println("  'd' exists: " + (cache2.get("d") != null));
        System.out.println();
        
        System.out.println("Example 4: Utility Methods");
        System.out.println("---------------------------");
        LRUCache<Integer, String> cache3 = new LRUCache<>(5);
        
        cache3.put(1, "one");
        cache3.put(2, "two");
        
        System.out.println("Contains key 1: " + cache3.containsKey(1));
        System.out.println("Contains key 5: " + cache3.containsKey(5));
        System.out.println("GetOrDefault(3, 'default'): " + cache3.getOrDefault(3, "default"));
        System.out.println("Cache size: " + cache3.size());
        
        cache3.clear();
        System.out.println("After clear, size: " + cache3.size());
        System.out.println();
        
        System.out.println("=== Examples Complete ===");
    }
}

