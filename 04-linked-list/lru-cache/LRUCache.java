import java.util.HashMap;
import java.util.Map;

class LRUCache {

    class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    // Remove a node from its current position.
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Insert a node at the MRU position.
    private void addToFront(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    // Refresh node's recency.
    private void moveToFront(Node node) {
        remove(node);
        addToFront(node);
    }

    // Remove the least recently used node.
    private Node removeLRU() {
        Node node = tail.prev;
        remove(node);
        return node;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }

        Node node = cache.get(key);
        moveToFront(node);

        return node.value;
    }

    public void put(int key, int value) {

        // Update existing entry.
        if (cache.containsKey(key)) {
            Node node = cache.get(key);
            node.value = value;
            moveToFront(node);
            return;
        }

        // Insert new entry.
        Node node = new Node(key, value);

        cache.put(key, node);
        addToFront(node);

        // Evict LRU if capacity is exceeded.
        if (cache.size() > capacity) {
            Node lru = removeLRU();
            cache.remove(lru.key);
        }
    }
}