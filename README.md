# LRU Cache Implementation in Java

## Overview

This project implements a Least Recently Used (LRU) cache from scratch in Java. An LRU cache is a data structure that maintains a fixed-size collection of key-value pairs, automatically evicting the least recently accessed item when the cache reaches its capacity. This is particularly useful in scenarios where you need fast access to frequently used data while managing memory constraints.

LRU caches are fundamental components in many real-world systems, from database query result caching to web browser history management. The challenge lies in achieving O(1) time complexity for both retrieval and insertion operations while maintaining the eviction policy.

## How It Works

### High-Level Design

The implementation uses a combination of two data structures to achieve O(1) operations:

1. **HashMap**: Provides O(1) key lookup to find nodes in the cache
2. **Doubly Linked List**: Maintains the access order, with the most recently used item at the front and the least recently used at the back

When an item is accessed via `get()`, it's moved to the front of the list. When a new item is added via `put()` and the cache is at capacity, the item at the back of the list (least recently used) is evicted.

### Key Design Decisions

I chose to implement my own doubly linked list nodes rather than using Java's `LinkedList` class for several reasons:

- **Control**: Direct control over node manipulation allows for more efficient pointer updates
- **Learning**: Building the linked list from scratch demonstrates understanding of fundamental data structures
- **Performance**: Avoiding the overhead of Java's generic `LinkedList` implementation

The use of dummy head and tail nodes simplifies the implementation by eliminating null checks when adding or removing nodes. This is a common pattern in linked list implementations that makes the code cleaner and less error-prone.

### Implementation Details

The cache maintains:
- A `HashMap<K, Node<K,V>>` for O(1) key-to-node mapping
- A doubly linked list where each node contains key, value, and pointers to previous/next nodes
- Dummy head and tail nodes to simplify edge case handling
- A size counter to track current cache size

**Get Operation Flow:**
1. Look up node in HashMap (O(1))
2. If found, move node to front of list (O(1))
3. Return value

**Put Operation Flow:**
1. Check if key exists in HashMap (O(1))
2. If exists: update value and move to front (O(1))
3. If not exists:
   - If at capacity: evict tail.prev (O(1))
   - Create new node and add to front (O(1))
   - Add to HashMap (O(1))

## Usage Examples

### Basic Usage

```java
// Create a cache with capacity of 3
LRUCache<String, Integer> cache = new LRUCache<>(3);

// Add items
cache.put("apple", 1);
cache.put("banana", 2);
cache.put("cherry", 3);

// Retrieve items
Integer value = cache.get("apple");  // Returns 1

// Adding a fourth item evicts the least recently used
cache.put("date", 4);
Integer evicted = cache.get("apple");  // Returns null (was evicted)
```

### Access Pattern Updates

```java
LRUCache<String, String> cache = new LRUCache<>(3);

cache.put("a", "first");
cache.put("b", "second");
cache.put("c", "third");

// Access "a" - this makes it recently used
cache.get("a");

// Add new item - "b" gets evicted (not "a")
cache.put("d", "fourth");

cache.get("a");  // Still exists
cache.get("b");  // Returns null (evicted)
```

### Utility Methods

```java
LRUCache<String, Integer> cache = new LRUCache<>(5);

cache.put("one", 1);
cache.put("two", 2);

// Check if key exists
boolean exists = cache.containsKey("one");  // true

// Get with default value
Integer value = cache.getOrDefault("three", 0);  // Returns 0

// Get cache size
int size = cache.size();  // 2

// Clear all entries
cache.clear();
size = cache.size();  // 0
```

### Thread-Safe Version

For concurrent applications, use `ThreadSafeLRUCache`:

```java
ThreadSafeLRUCache<String, Integer> cache = new ThreadSafeLRUCache<>(10);

// Thread-safe operations
cache.put("key", 42);
Integer value = cache.get("key");  // Thread-safe retrieval
```

## Complexity Analysis

### Time Complexity

- **get(key)**: O(1)
  - HashMap lookup: O(1)
  - Moving node to front: O(1) (pointer updates only)
  
- **put(key, value)**: O(1)
  - HashMap operations: O(1)
  - List operations (add/remove): O(1)
  - Eviction (if needed): O(1)

- **containsKey(key)**: O(1)
  - HashMap lookup: O(1)

- **size()**: O(1)
  - Returns cached size value

- **clear()**: O(n)
  - Must remove all n items from HashMap and reset list

### Space Complexity

- **Overall**: O(capacity)
  - HashMap stores at most `capacity` entries: O(capacity)
  - Doubly linked list stores at most `capacity` nodes: O(capacity)
  - Additional space for dummy nodes and pointers: O(1)

The space complexity is linear with respect to capacity, which is expected for a fixed-size cache.

## Design Trade-offs

### HashMap + Doubly Linked List vs Alternatives

**Why not just use a HashMap?**
- A HashMap alone can't track access order efficiently. We'd need to maintain a separate timestamp or access counter, which complicates eviction logic.

**Why not use Java's LinkedHashMap?**
- While `LinkedHashMap` with `accessOrder=true` provides LRU functionality, implementing from scratch demonstrates deeper understanding of the underlying mechanisms. It also allows for customisation and learning.

**Why not use a single data structure?**
- No single standard data structure provides both O(1) lookup and O(1) ordered insertion/removal. The combination of HashMap and doubly linked list leverages the strengths of each.

### Thread-Safe Implementation Trade-offs

The thread-safe version uses `ReentrantReadWriteLock` instead of `synchronized` blocks:

**Advantages:**
- Better concurrency: multiple threads can read simultaneously
- Read operations are more frequent than writes in typical cache usage
- More granular control over locking

**Disadvantages:**
- Slightly more complex implementation
- Lock acquisition overhead (though minimal)
- The `get()` method requires lock upgrading (read to write) when moving nodes, which adds complexity

For single-threaded applications, the basic `LRUCache` is more efficient. For multi-threaded scenarios, `ThreadSafeLRUCache` provides the necessary safety guarantees.

## Real-World Applications

### Database Query Caching

Database systems often cache frequently executed query results. An LRU cache ensures that the most commonly accessed query results remain in memory, improving response times for repeated queries while automatically managing memory usage.

### Web Browser History

Browsers use LRU-like eviction policies to manage the back/forward history. Recently visited pages are kept accessible, while older entries are removed when memory limits are reached.

### Content Delivery Networks (CDNs)

CDNs cache web content at edge servers. LRU eviction helps ensure that popular content remains cached while less frequently accessed content is evicted to make room for new items.

### Operating System Page Replacement

Operating systems use LRU-like algorithms (with variations) to decide which memory pages to swap out when physical memory is full. This ensures frequently accessed pages remain in fast memory.

### API Response Caching

Backend services often cache API responses to reduce database load and improve response times. An LRU cache can store responses for frequently requested endpoints, automatically evicting stale or less popular responses.

## Testing

The implementation includes comprehensive unit tests covering:

- Basic put and get operations
- Eviction behaviour when at capacity
- Access pattern updates (getting items updates their position)
- Edge cases (empty cache, single-item cache, null values)
- Utility methods (containsKey, getOrDefault, clear)
- Error handling (invalid capacity)

Run tests using JUnit 5:

```bash
javac -cp junit-platform-console-standalone.jar *.java
java -cp .:junit-platform-console-standalone.jar org.junit.platform.console.ConsoleLauncher --class-path . --scan-class-path
```

## Project Structure

```
java-lru-cache/
├── LRUCache.java              # Main LRU cache implementation
├── ThreadSafeLRUCache.java    # Thread-safe version (bonus)
├── LRUCacheTest.java          # Comprehensive unit tests
└── README.md                  # This file
```

## Future Enhancements

Potential improvements for future iterations:

- **Time-based expiration**: Add TTL (time-to-live) support for cache entries
- **Statistics tracking**: Track hit/miss rates for cache performance analysis
- **Configurable eviction policies**: Support for LFU (Least Frequently Used) or other policies
- **Persistence**: Save cache state to disk for application restarts
- **Distributed caching**: Extend to work across multiple JVM instances

## Conclusion

This LRU cache implementation demonstrates the importance of combining data structures to solve real-world performance problems. By leveraging the strengths of both HashMap and doubly linked lists, we achieve efficient O(1) operations while maintaining the LRU eviction semantics required for effective caching.

The implementation shows careful consideration of edge cases, thread-safety concerns, and practical usage patterns that are essential in production backend systems.

