#include <unordered_map>
using namespace std;

class LRUCache
{

private:
    struct Node
    {
        int key, value;
        Node *prev;
        Node *next;

        Node(int k, int v)
        {
            key = k;
            value = v;
            prev = nullptr;
            next = nullptr;
        }
    };

    int capacity;
    unordered_map<int, Node *> cache;

    Node *head;
    Node *tail;

    // Remove node from its current position.
    void remove(Node *node)
    {
        node->prev->next = node->next;
        node->next->prev = node->prev;
    }

    // Insert node at the MRU position.
    void addToFront(Node *node)
    {
        node->next = head->next;
        node->prev = head;

        head->next->prev = node;
        head->next = node;
    }

    // Refresh node's recency.
    void moveToFront(Node *node)
    {
        remove(node);
        addToFront(node);
    }

    // Remove the least recently used node.
    Node *removeLRU()
    {
        Node *node = tail->prev;
        remove(node);
        return node;
    }

public:
    LRUCache(int capacity)
    {
        this->capacity = capacity;

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head->next = tail;
        tail->prev = head;
    }

    int get(int key)
    {
        if (cache.find(key) == cache.end())
        {
            return -1;
        }

        Node *node = cache[key];
        moveToFront(node);

        return node->value;
    }

    void put(int key, int value)
    {

        // Update existing entry.
        if (cache.find(key) != cache.end())
        {
            Node *node = cache[key];

            node->value = value;
            moveToFront(node);
            return;
        }

        // Insert new entry.
        Node *node = new Node(key, value);

        cache[key] = node;
        addToFront(node);

        // Evict LRU if capacity is exceeded.
        if (cache.size() > capacity)
        {
            Node *lru = removeLRU();

            cache.erase(lru->key);
            delete lru;
        }
    }

    // Release all dynamically allocated nodes.
    ~LRUCache()
    {
        Node *current = head;

        while (current != nullptr)
        {
            Node *nextNode = current->next;
            delete current;
            current = nextNode;
        }
    }
};