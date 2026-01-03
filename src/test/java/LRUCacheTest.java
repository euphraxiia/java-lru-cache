import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LRUCacheTest {
    
    private LRUCache<String, Integer> cache;
    
    @BeforeEach
    void setUp() {
        cache = new LRUCache<>(3);
    }
    
    @Test
    void testBasicPutAndGet() {
        cache.put("one", 1);
        cache.put("two", 2);
        cache.put("three", 3);
        assertEquals(1, cache.get("one"));
        assertEquals(2, cache.get("two"));
        assertEquals(3, cache.get("three"));
        assertEquals(3, cache.size());
    }
    
    @Test
    void testGetNonExistentKey() {
        cache.put("one", 1);
        assertNull(cache.get("nonexistent"));
        assertEquals(1, cache.size());
    }
    
    @Test
    void testUpdateExistingKey() {
        cache.put("one", 1);
        cache.put("one", 10);
        assertEquals(10, cache.get("one"));
        assertEquals(1, cache.size());
    }
    
    @Test
    void testEvictionWhenAtCapacity() {
        cache.put("one", 1);
        cache.put("two", 2);
        cache.put("three", 3);
        cache.put("four", 4);
        assertNull(cache.get("one"));
        assertEquals(2, cache.get("two"));
        assertEquals(3, cache.get("three"));
        assertEquals(4, cache.get("four"));
        assertEquals(3, cache.size());
    }
    
    @Test
    void testAccessPatternUpdatesLRU() {
        cache.put("one", 1);
        cache.put("two", 2);
        cache.put("three", 3);
        cache.get("one");
        cache.put("four", 4);
        assertEquals(1, cache.get("one"));
        assertNull(cache.get("two"));
        assertEquals(3, cache.get("three"));
        assertEquals(4, cache.get("four"));
    }
    
    @Test
    void testMultipleAccessesUpdateOrder() {
        cache.put("one", 1);
        cache.put("two", 2);
        cache.put("three", 3);
        cache.get("three");
        cache.get("two");
        cache.get("one");
        cache.put("four", 4);
        assertNull(cache.get("three"));
        assertEquals(1, cache.get("one"));
        assertEquals(2, cache.get("two"));
        assertEquals(4, cache.get("four"));
    }
    
    @Test
    void testUpdateMovesToFront() {
        cache.put("one", 1);
        cache.put("two", 2);
        cache.put("three", 3);
        cache.put("one", 10);
        cache.put("four", 4);
        assertEquals(10, cache.get("one"));
        assertNull(cache.get("two"));
    }
    
    @Test
    void testEmptyCache() {
        assertEquals(0, cache.size());
        assertNull(cache.get("any"));
        assertFalse(cache.containsKey("any"));
    }
    
    @Test
    void testSingleItemCache() {
        LRUCache<String, Integer> singleCache = new LRUCache<>(1);
        singleCache.put("one", 1);
        assertEquals(1, singleCache.get("one"));
        assertEquals(1, singleCache.size());
        singleCache.put("two", 2);
        assertNull(singleCache.get("one"));
        assertEquals(2, singleCache.get("two"));
        assertEquals(1, singleCache.size());
    }
    
    @Test
    void testClear() {
        cache.put("one", 1);
        cache.put("two", 2);
        cache.put("three", 3);
        assertEquals(3, cache.size());
        cache.clear();
        assertEquals(0, cache.size());
        assertNull(cache.get("one"));
        assertNull(cache.get("two"));
        assertNull(cache.get("three"));
        assertFalse(cache.containsKey("one"));
    }
    
    @Test
    void testContainsKey() {
        cache.put("one", 1);
        cache.put("two", 2);
        cache.put("three", 3);
        assertTrue(cache.containsKey("one"));
        assertTrue(cache.containsKey("two"));
        assertTrue(cache.containsKey("three"));
        cache.containsKey("one");
        cache.put("four", 4);
        assertNull(cache.get("one"));
        assertTrue(cache.containsKey("two"));
        assertTrue(cache.containsKey("three"));
        assertTrue(cache.containsKey("four"));
    }
    
    @Test
    void testGetOrDefault() {
        cache.put("one", 1);
        assertEquals(1, cache.getOrDefault("one", 999));
        assertEquals(999, cache.getOrDefault("nonexistent", 999));
        cache.put("two", 2);
        cache.put("three", 3);
        cache.getOrDefault("one", 999);
        cache.put("four", 4);
        assertEquals(1, cache.get("one"));
        assertNull(cache.get("two"));
    }
    
    @Test
    void testGetCapacity() {
        assertEquals(3, cache.getCapacity());
        LRUCache<String, Integer> largeCache = new LRUCache<>(100);
        assertEquals(100, largeCache.getCapacity());
    }
    
    @Test
    void testInvalidCapacity() {
        assertThrows(IllegalArgumentException.class, () -> {
            new LRUCache<>(0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new LRUCache<>(-1);
        });
    }
    
    @Test
    void testComplexAccessPattern() {
        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("c", 3);
        cache.get("b");
        cache.get("a");
        cache.put("d", 4);
        assertNull(cache.get("c"));
        assertEquals(1, cache.get("a"));
        assertEquals(2, cache.get("b"));
        assertEquals(4, cache.get("d"));
        cache.get("d");
        cache.get("b");
        cache.put("e", 5);
        assertNull(cache.get("a"));
        assertEquals(2, cache.get("b"));
        assertEquals(4, cache.get("d"));
        assertEquals(5, cache.get("e"));
    }
    
    @Test
    void testGenericTypes() {
        LRUCache<Integer, String> intCache = new LRUCache<>(2);
        intCache.put(1, "one");
        intCache.put(2, "two");
        assertEquals("one", intCache.get(1));
        assertEquals("two", intCache.get(2));
        intCache.put(3, "three");
        assertNull(intCache.get(1));
    }
    
    @Test
    void testNullValues() {
        cache.put("null", null);
        assertNull(cache.get("null"));
        assertTrue(cache.containsKey("null"));
    }
}
