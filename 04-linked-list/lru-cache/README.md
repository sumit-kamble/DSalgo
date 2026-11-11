# LRU Cache — Least Recently Used Cache

| Property         | Details                                                    |
| ---------------- | ---------------------------------------------------------- |
| LeetCode         | [146. LRU Cache](https://leetcode.com/problems/lru-cache/) |
| Difficulty       | Medium                                                     |
| Topics           | HashMap, Doubly Linked List, Design                        |
| Pattern          | HashMap + Doubly Linked List                               |
| Languages        | Java 17, C++17                                             |
| Time Complexity  | O(1) average for get and put                               |
| Space Complexity | O(C), C = cache capacity                                   |

---

## 1. Problem Statement

Design a data structure that follows the **Least Recently Used (LRU) Cache** eviction policy.

Implement an LRUCache class with:

- `LRUCache(int capacity)` — Initialize the cache with a positive capacity.
- `int get(int key)` — Return the value if the key exists; otherwise return -1. Accessing a key makes it recently used.
- `void put(int key, int value)` — Insert or update the key-value pair. If capacity is exceeded, evict the least recently used entry.

### Example

**Input:**

```text
LRUCache cache = new LRUCache(2);

cache.put(1, 10);
cache.put(2, 20);

cache.get(1);

cache.put(3, 30);

cache.get(2);

cache.put(4, 40);

cache.get(1);
cache.get(3);
cache.get(4);
```

**Output:**

```text
null
null
10
null
-1
null
-1
30
40
```

### Explanation

1. Insert key 1 → `[1]`
2. Insert key 2 → `[2, 1]`
3. Access key 1 → `[1, 2]`
4. Insert key 3 → Evict key 2 → `[3, 1]`
5. Access key 2 → Return -1
6. Insert key 4 → Evict key 1 → `[4, 3]`
7. Access key 1 → Return -1
8. Access key 3 → Return 30 → `[3, 4]`
9. Access key 4 → Return 40 → `[4, 3]`

**Notation:** List order is MRU → LRU.

---

## 2. Requirements & Clarifications

| Requirement         | Expected Behavior               |
| ------------------- | ------------------------------- |
| Missing key         | Return -1                       |
| Existing key in get | Return value and update recency |
| Existing key in put | Update value and recency        |
| New key             | Insert at MRU position          |
| Cache full          | Evict LRU entry                 |
| Duplicate keys      | Not allowed                     |

### Key Observations

1. We need fast key lookup.
2. We need to maintain access order.
3. We need to remove any node in constant time.
4. The least recently used node must always be identifiable.

---

## 3. Intuition

### First Thought: HashMap

A HashMap provides O(1) average lookup.

However, it does not maintain access order.

We cannot efficiently determine which key was least recently used.

### Second Thought: Doubly Linked List

A doubly linked list can maintain usage order.

- Head → Most Recently Used (MRU)
- Tail → Least Recently Used (LRU)

We can insert and remove nodes in O(1).

However, searching for a key requires O(n).

### Key Insight

Combine both data structures.

**HashMap + Doubly Linked List = O(1) average cache operations.**

| Data Structure     | Responsibility                  |
| ------------------ | ------------------------------- |
| HashMap            | Map key to its linked-list node |
| Doubly Linked List | Maintain recency order          |
| Head               | Track MRU boundary              |
| Tail               | Track LRU boundary              |

---

## 4. Approaches

### Approach 1: HashMap + Timestamp

**Idea:**

Store the value and last-access timestamp for every key.

When eviction is needed, iterate over all entries and find the oldest timestamp.

**Complexity:**

- get: O(1) average
- put without eviction: O(1) average
- put with eviction: O(n)
- Space: O(C)

**Limitation:** Eviction requires scanning all cache entries.

### Approach 2: HashMap + Doubly Linked List

**Idea:**

Maintain direct references to nodes using a HashMap and maintain recency using a doubly linked list.

**Operations:**

1. get: Lookup node and move it to the front.
2. put existing key: Update value and move to front.
3. put new key: Insert at front.
4. Eviction: Remove the node immediately before tail.

**Complexity:**

- get: O(1) average
- put: O(1) average
- Space: O(C)

**Optimal approach:** HashMap + Doubly Linked List.

---

## 5. Visual Explanation

### Doubly Linked List

```mermaid
flowchart LR
    H[HEAD Dummy] <--> A[Key 3]
    A <--> B[Key 1]
    B <--> T[TAIL Dummy]

    style A fill:#166534,color:#ffffff
    style B fill:#475569,color:#ffffff
```

- Key 3: MRU
- Key 1: LRU
- `tail.prev`: Always points to the LRU node when the cache is non-empty.

### Helper Methods

| Method            | Responsibility                      |
| ----------------- | ----------------------------------- |
| remove(node)      | Detach an existing node             |
| addToFront(node)  | Insert immediately after head       |
| moveToFront(node) | Refresh recency                     |
| removeLRU()       | Remove node immediately before tail |

### Important Invariants

1. Every real node exists in both the HashMap and linked list.
2. HashMap keys match the keys stored in their referenced nodes.
3. Head's next node is the MRU.
4. Tail's previous node is the LRU.
5. The linked list contains no duplicate nodes.
6. Number of HashMap entries equals the number of real linked-list nodes.

---

## 6. Dry Run

**Capacity = 2**

Operations:

```text
put(1, 10)
put(2, 20)
get(1)
put(3, 30)
get(2)
put(4, 40)
get(1)
get(3)
get(4)
```

| Operation | Result  | Cache (MRU → LRU) |
| --------- | ------- | ----------------- |
| put(1,10) | Insert  | 1                 |
| put(2,20) | Insert  | 2 → 1             |
| get(1)    | 10      | 1 → 2             |
| put(3,30) | Evict 2 | 3 → 1             |
| get(2)    | -1      | 3 → 1             |
| put(4,40) | Evict 1 | 4 → 3             |
| get(1)    | -1      | 4 → 3             |
| get(3)    | 30      | 3 → 4             |
| get(4)    | 40      | 4 → 3             |

### Detailed Trace: put(3, 30)

Before insertion:

```text
HEAD <-> [1] <-> [2] <-> TAIL
         MRU      LRU
```

Insert key 3:

```text
HEAD <-> [3] <-> [1] <-> [2] <-> TAIL
         MRU
```

Evict LRU:

```text
HEAD <-> [3] <-> [1] <-> TAIL
         MRU      LRU
```

Key 2 must be removed from both the linked list and HashMap.

---

## 7. Java Solution

**Source file:** [LRUCache.java](./LRUCache.java)

### Complete Implementation

```java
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
```

### Important Implementation Details

- `containsKey()` checks whether the entry exists.
- `moveToFront()` updates recency.
- `tail.prev` identifies the LRU node.
- Always remove an evicted entry from both data structures.

---

## 8. C++ Solution

**Source file:** [lru_cache.cpp](./lru_cache.cpp)

### Complete Implementation

```cpp
#include <unordered_map>
using namespace std;

class LRUCache {

private:
    struct Node {
        int key, value;
        Node* prev;
        Node* next;

        Node(int k, int v) {
            key = k;
            value = v;
            prev = nullptr;
            next = nullptr;
        }
    };

    int capacity;
    unordered_map<int, Node*> cache;

    Node* head;
    Node* tail;

    // Remove node from its current position.
    void remove(Node* node) {
        node->prev->next = node->next;
        node->next->prev = node->prev;
    }

    // Insert node at the MRU position.
    void addToFront(Node* node) {
        node->next = head->next;
        node->prev = head;

        head->next->prev = node;
        head->next = node;
    }

    // Refresh node's recency.
    void moveToFront(Node* node) {
        remove(node);
        addToFront(node);
    }

    // Remove the least recently used node.
    Node* removeLRU() {
        Node* node = tail->prev;
        remove(node);
        return node;
    }

public:
    LRUCache(int capacity) {
        this->capacity = capacity;

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head->next = tail;
        tail->prev = head;
    }

    int get(int key) {
        if (cache.find(key) == cache.end()) {
            return -1;
        }

        Node* node = cache[key];
        moveToFront(node);

        return node->value;
    }

    void put(int key, int value) {

        // Update existing entry.
        if (cache.find(key) != cache.end()) {
            Node* node = cache[key];

            node->value = value;
            moveToFront(node);
            return;
        }

        // Insert new entry.
        Node* node = new Node(key, value);

        cache[key] = node;
        addToFront(node);

        // Evict LRU if capacity is exceeded.
        if (cache.size() > capacity) {
            Node* lru = removeLRU();

            cache.erase(lru->key);
            delete lru;
        }
    }

    // Release all dynamically allocated nodes.
    ~LRUCache() {
        Node* current = head;

        while (current != nullptr) {
            Node* nextNode = current->next;
            delete current;
            current = nextNode;
        }
    }
};
```

---

## 9. Complexity Analysis

Let C = cache capacity.

| Operation         | Time Complexity |
| ----------------- | --------------- |
| HashMap lookup    | O(1) average    |
| remove(node)      | O(1)            |
| addToFront(node)  | O(1)            |
| moveToFront(node) | O(1)            |
| removeLRU()       | O(1)            |
| get(key)          | O(1) average    |
| put(key,value)    | O(1) average    |

**Space Complexity: O(C)**

- HashMap stores at most C entries.
- Doubly linked list stores at most C real nodes.
- Two dummy nodes require O(1) additional space.

**Worst-case consideration:** HashMap operations can degrade to O(n) in pathological collision scenarios.

---

## 10. Edge Cases & Test Cases

| Test Case           | Expected Behavior                      |
| ------------------- | -------------------------------------- |
| Capacity = 1        | Only one entry remains                 |
| Capacity = 0        | Every insertion is immediately evicted |
| Missing key         | Return -1                              |
| Existing key update | Update value and refresh recency       |
| Get existing key    | Move node to front                     |
| Update LRU entry    | It becomes MRU                         |
| Repeated get        | Recency remains correct                |
| Full cache          | Evict LRU                              |

### Important Test

```java
LRUCache cache = new LRUCache(2);

cache.put(1, 10);
cache.put(2, 20);
cache.put(1, 100);
cache.put(3, 30);

System.out.println(cache.get(1)); // 100
System.out.println(cache.get(2)); // -1
System.out.println(cache.get(3)); // 30
```

### Common Mistakes

- Updating value without updating recency.
- Moving a node incorrectly.
- Forgetting to update both structures during eviction.
- Removing the MRU instead of the LRU.
- Incorrect pointer updates.
- Memory leaks in C++.
- Ignoring zero-capacity behavior if supporting it.

---

## 11. Trade-offs

| Approach                     | Advantages                      | Disadvantages             |
| ---------------------------- | ------------------------------- | ------------------------- |
| HashMap + Timestamp          | Easy to understand              | O(n) eviction             |
| HashMap + Singly Linked List | Less pointer overhead           | O(n) arbitrary deletion   |
| HashMap + Doubly Linked List | O(1) average operations         | Manual pointer management |
| Java LinkedHashMap           | Simple built-in implementation  | Hides internal mechanics  |
| C++ unordered_map + list     | Standard library implementation | Less manual control       |

---

## 12. Interview Follow-up Questions

### Q1. Why HashMap + Doubly Linked List?

HashMap provides O(1) average lookup. Doubly linked list provides O(1) insertion and deletion using a node reference.

### Q2. Why not use a Queue?

A Queue follows FIFO, whereas LRU depends on access recency.

### Q3. Why not use a singly linked list?

Removing an arbitrary node requires finding its previous node, which takes O(n).

### Q4. How would you make it thread-safe?

Protect HashMap and linked-list modifications with the same lock so each cache operation is atomic.

### Q5. How would you implement LFU Cache?

Use:

- Key-to-node HashMap.
- Frequency-to-doubly-linked-list HashMap.
- Minimum frequency tracking.

### Q6. How would you support TTL?

Store expiration timestamps and use background cleanup or an expiration priority queue. Use a monotonic clock for elapsed-time calculations.

### Q7. How would you support variable-sized entries?

Maintain a total weight and evict LRU entries until the total weight is within the configured memory budget.

### Q8. How would you implement a distributed cache?

Consider Redis, partitioning, replication, consistency, failover, and eviction policies.

### Q9. Is HashMap lookup guaranteed O(1)?

No. O(1) is average-case complexity; pathological collisions can degrade performance.

---

## 13. Three-Minute Interview Explanation

**Problem:** Design a fixed-capacity cache that supports O(1) average get and put operations with LRU eviction.

**Brute Force:** A HashMap with timestamps allows fast lookup but requires O(n) scanning during eviction.

**Optimal Approach:** Combine a HashMap with a Doubly Linked List.

**HashMap:** Maps keys directly to nodes.

**Doubly Linked List:** Maintains access order, with MRU at the head and LRU at the tail.

**Get:** Lookup the node, move it to the front, return its value.

**Put:** Update and move existing nodes to the front, or insert new nodes at the front. If capacity is exceeded, remove the node before tail and erase its key from the HashMap.

**Complexity:** O(1) average time per operation and O(C) space.

---
