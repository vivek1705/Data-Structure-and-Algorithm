package Hash;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class ChainingHashTable<K, V> {
    private static final int SIZE = 10; // Size of the hash table
    private List<LinkedList<Entry<K, V>>> table; // List of linked lists for storing entries

    public ChainingHashTable() {
        table = new ArrayList<>(SIZE); // Initialize the table with empty linked lists
        for (int i = 0; i < SIZE; i++) {
            table.add(new LinkedList<>());
        }
    }

    // Hash function to calculate the index for a given key
    private int hash(K key) {
        return key.hashCode() % SIZE;
    }

    // Insert a key-value pair into the hash table
    public void put(K key, V value) {
        int index = hash(key); // Calculate the index based on the key
        LinkedList<Entry<K, V>> bucket = table.get(index); // Get the linked list at the index

        // Check if the key already exists in the list and update the value if it does
        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                entry.setValue(value);
                return;
            }
        }

        // If the key doesn't exist, add a new entry to the linked list
        bucket.add(new Entry<>(key, value));
    }

    // Get the value associated with a key
    public V get(K key) {
        int index = hash(key); // Calculate the index based on the key
        LinkedList<Entry<K, V>> bucket = table.get(index); // Get the linked list at the index

        // Search for the key in the linked list and return the value if found
        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                return entry.getValue();
            }
        }

        return null; // Key not found
    }

    // Inner class for storing key-value pairs
    private static class Entry<K, V> {
        private K key;
        private V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }

        public void setValue(V value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        ChainingHashTable<String, Integer> hashTable = new ChainingHashTable<>();

        // Insert key-value pairs
        hashTable.put("Alice", 25);
        hashTable.put("Bob", 30);
        hashTable.put("Charlie", 35);

        // Retrieve values by key
        System.out.println("Alice's age: " + hashTable.get("Alice"));
        System.out.println("Bob's age: " + hashTable.get("Bob"));
        System.out.println("Charlie's age: " + hashTable.get("Charlie"));
    }
}

