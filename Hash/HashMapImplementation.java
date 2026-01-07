package Hash;

import java.util.*;

public class HashMapImplementation {

    // Generic HashMap class
    static class HashMap<K, V> {

        // Node class represents key-value pair
        private class Node {
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n; // number of nodes
        private int N; // number of buckets
        // array of LinkedLists 
        private LinkedList<Node> buckets[]; //[buckets[] is an name of array and linkedlist<node> is an type of buckets]

        @SuppressWarnings("unchecked")
        public HashMap() {
            this.N = 4;
            this.buckets = new LinkedList[N];  // initialize linkedlist 
            for (int i = 0; i < N; i++) {
                buckets[i] = new LinkedList<>();
            }
        }

        // Hash function to get index for key
        private int hashFunction(K key) {
            int bi = key.hashCode();
            return Math.abs(bi) % N;
        }

        // Searches key in the LinkedList at bucket index
        private int searchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi];
            for (int i = 0; i < ll.size(); i++) {
                if (ll.get(i).key == key) {
                    return i; // data index in linked list
                }
            }
            return -1;
        }

        // Rehashes when load factor exceeds threshold
        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node>[] oldBucket = buckets;
            N = N * 2;
            buckets = new LinkedList[N];
            
            for (int i = 0; i < N; i++) {        // empty linkedlist
                buckets[i] = new LinkedList<>();
            }

            n = 0; // reset count and reinsert all entries
            for (int i = 0; i < oldBucket.length; i++) {
                for (Node node : oldBucket[i]) {
                    put(node.key, node.value);
                }
            }
        }

        // PUT operation
        public void put(K key, V value) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi); 

            if (di == -1) { // key doesnt exists 
                buckets[bi].add(new Node(key, value));
                n++;
            } else { // key exists
                Node node = buckets[bi].get(di);
                node.value = value;
            }

            double lambda = (double) n / N;
            if (lambda > 2.0) {
                rehash();
            }
        }

        // GET operation
        public V get(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di == -1) return null;
            else return buckets[bi].get(di).value;
        }

        // REMOVE operation
        public V remove(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di == -1) return null;
            else {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }
        }

        // CONTAINS operation
        public boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            return di != -1;
        }

        // Returns list of keys
        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();
            for (int i = 0; i < buckets.length; i++) {
                for (Node node : buckets[i]) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        // Checks if map is empty
        public boolean isEmpty() {
            return n == 0;
        }
    }

    // Main method to test functionality
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        map.put("India", 190);
        map.put("China", 200);
        map.put("US", 50);

        ArrayList<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key + " : " + map.get(key));
        }

        System.out.println("Removing India: " + map.remove("India"));
        System.out.println("India Exists? " + map.containsKey("India"));
        System.out.println("Get India: " + map.get("India"));
    }
}
