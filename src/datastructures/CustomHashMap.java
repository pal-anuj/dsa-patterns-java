package datastructures;

import java.util.Objects;

public class CustomHashMap<K, V> {
    //    Implement your own HashMap from scratch (put, get, resize, handle collisions)

    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final double LOAD_FACTOR = 0.75;
    private Node<K, V>[] buckets;
    private int capacity = 16;
    private int size = 0;

    public CustomHashMap() {
        buckets = new Node[capacity];
    }

    private int getBucketIndex(K key) {
        int hash = Objects.hashCode(key);
        // avoid negative index
        return Math.abs(hash) % capacity;
    }

    /*
     * How put() works
     * Calculate hash
     * Find bucket index
     * If key exists → update value
     * Else insert node
     * Check load factor
     * Resize if needed
     * */
    public void put(K key, V value) {
        int index = getBucketIndex(key);
        Node<K, V> head = buckets[index];

        // Check if key already exists
        while (head != null) {
            if (Objects.equals(head.key, key)) {
                head.value = value;
                return;
            }

            head = head.next;
        }

        // Insert new node at beginning
        Node<K, V> newNode = new Node<>(key, value);

        newNode.next = buckets[index];
        buckets[index] = newNode;

        size++;

        // Resize if needed
        double currenLoad = (1.0 * size) / capacity;

        if (currenLoad >= LOAD_FACTOR) {
            resize();
        }
    }

    /*
     * How get() works
     * Calculate bucket index
     * Traverse linked list
     * Compare keys
     * Return value
     * */
    public V get(K key) {

        int index = getBucketIndex(key);

        Node<K, V> head = buckets[index];

        while (head != null) {
            if (Objects.equals(head.key, key)) {
                return head.value;
            }

            head = head.next;
        }
        return null;
    }

    private void resize() {

        int oldCapacity = capacity;
        capacity = capacity * 2;

        Node<K, V>[] oldBucket = buckets;

        buckets = new Node[capacity];

        size = 0;

        // Reinsert all entries
        for (int i = 0; i < oldCapacity; i++) {
            Node<K, V> head = oldBucket[i];
            while (head != null) {
                put(head.key, head.value);
                head = head.next;
            }
        }
    }


    public void printMap() {
        for (int i = 0; i < capacity; i++) {

            Node<K, V> head = buckets[i];
            System.out.print(i + " -> ");

            while (head != null) {
                System.out.print("[" + head.key + "=" + head.value + "] ");
                head = head.next;
            }
            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {

        CustomHashMap<String, Integer> map = new CustomHashMap<>();

        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        map.put("A", 100);
        map.put("A1", 100);
        map.put("A2", 100);
        map.put("A3", 100);
        map.put("A4", 100);
        map.put("A5", 100);

        System.out.println(map.get("A")); // 100
        System.out.println(map.get("B")); // 2
        System.out.println(map.get("X")); // null

        map.printMap();
    }

}
