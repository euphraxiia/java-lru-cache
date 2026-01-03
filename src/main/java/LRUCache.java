import java.util.HashMap;
import java.util.Map;

// LRU Cache: O(1) get/put using HashMap + doubly linked list
public class LRUCache<K, V> {
    
    // Node for doubly linked list tracking access order
    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> prev;
        Node<K, V> next;
        
        Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.prev = null;
            this.next = null;
        }
    }
    
    private final int capacity;
    private int size;
    private final Map<K, Node<K, V>> cache;
    // head.next = most recent, tail.prev = least recent
    private final Node<K, V> head;
    private final Node<K, V> tail;
    
    public LRUCache(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        
        this.capacity = capacity;
        this.size = 0;
        this.cache = new HashMap<>();
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        head.next = tail;
        tail.prev = head;
    }
    
    public V get(K key) {
        Node<K, V> node = cache.get(key);
        if (node == null) {
            return null;
        }
        moveToFront(node);
        return node.value;
    }
    
    public V getOrDefault(K key, V defaultValue) {
        V value = get(key);
        return value != null ? value : defaultValue;
    }
    
    public void put(K key, V value) {
        Node<K, V> node = cache.get(key);
        if (node != null) {
            node.value = value;
            moveToFront(node);
        } else {
            if (size >= capacity) {
                evictLRU();
            }
            node = new Node<>(key, value);
            addToFront(node);
            cache.put(key, node);
            size++;
        }
    }
    
    public boolean containsKey(K key) {
        return cache.containsKey(key);
    }
    
    public int size() {
        return size;
    }
    
    public int getCapacity() {
        return capacity;
    }
    
    public void clear() {
        cache.clear();
        head.next = tail;
        tail.prev = head;
        size = 0;
    }
    
    private void moveToFront(Node<K, V> node) {
        removeNode(node);
        addToFront(node);
    }
    
    private void addToFront(Node<K, V> node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }
    
    private void removeNode(Node<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    
    private void evictLRU() {
        Node<K, V> lruNode = tail.prev;
        if (lruNode == head) {
            return;
        }
        removeNode(lruNode);
        cache.remove(lruNode.key);
        size--;
    }
}

