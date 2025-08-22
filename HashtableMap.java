import java.util.LinkedList;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

/**
 * Implementation of a hash table map that uses chaining with linked lists to handle collisions.
 * @param <KeyType> the type of keys maintained by this map
 * @param <ValueType> the type of mapped values
 */
public class HashtableMap<KeyType, ValueType> implements MapADT<KeyType, ValueType> {

    /**
     * Inner class to store key-value pairs.
     */
    protected class Pair {
        public KeyType key;
        public ValueType value;

        public Pair(KeyType key, ValueType value) {
            this.key = key;
            this.value = value;
        }
    }

    // Default capacity
    private static final int DEFAULT_CAPACITY = 64;

    // Load factor threshold for resizing
    private static final double LOAD_FACTOR_THRESHOLD = 0.8;

    // Array of linked lists for chaining
    protected LinkedList<Pair>[] table;

    // Number of key-value pairs stored
    private int size;

    /**
     * Constructor with specified capacity.
     * @param capacity the initial capacity of the hash table
     */
    @SuppressWarnings("unchecked")
    public HashtableMap(int capacity) {
        this.table = (LinkedList<Pair>[]) new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            this.table[i] = null;
        }
        this.size = 0;
    }

    /**
     * Default constructor with capacity 64.
     */
    @SuppressWarnings("unchecked")
    public HashtableMap() {
        this.table = (LinkedList<Pair>[]) new LinkedList[DEFAULT_CAPACITY];
        for (int i = 0; i < DEFAULT_CAPACITY; i++) {
            this.table[i] = null;
        }
        this.size = 0;
    }

    /**
     * Helper method to compute hash index for a key.
     */
    private int getIndex(KeyType key) {
        int hashCode = key.hashCode();
        return Math.abs(hashCode) % getCapacity();
    }

    /**
     * Helper method to resize the table when load factor exceeds threshold.
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        int oldCapacity = getCapacity();
        int newCapacity = oldCapacity * 2;
        LinkedList<Pair>[] oldTable = table;

        table = (LinkedList<Pair>[]) new LinkedList[newCapacity];
        for (int i = 0; i < newCapacity; i++) {
            table[i] = null;
        }

        size = 0; // Will re-insert all pairs, so reset size

        // Rehash all existing pairs
        for (int i = 0; i < oldCapacity; i++) {
            if (oldTable[i] != null) {
                for (Pair pair : oldTable[i]) {
                    put(pair.key, pair.value);
                }
            }
        }
    }

    @Override
    public void put(KeyType key, ValueType value) throws IllegalArgumentException {
        if (key == null) {
            throw new NullPointerException("Key cannot be null");
        }

        int index = getIndex(key);

        if (table[index] == null) {
            table[index] = new LinkedList<>();
        } else {
            // Check if key already exists
            for (Pair pair : table[index]) {
                if (pair.key.equals(key)) {
                    throw new IllegalArgumentException("Key already exists");
                }
            }
        }

        // Add new pair
        table[index].add(new Pair(key, value));
        size++;

        // Check load factor and resize if needed
        if ((double) size / getCapacity() >= LOAD_FACTOR_THRESHOLD) {
            resize();
        }
    }

    @Override
    public boolean containsKey(KeyType key) {
        if (key == null) {
            return false;
        }
        int index = getIndex(key);
        if (table[index] == null) {
            return false;
        }
        for (Pair pair : table[index]) {
            if (pair.key.equals(key)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public ValueType get(KeyType key) throws NoSuchElementException {
        if (key == null) {
            throw new NullPointerException("Key cannot be null");
        }
        int index = getIndex(key);
        if (table[index] == null) {
            throw new NoSuchElementException("Key not found");
        }
        for (Pair pair : table[index]) {
            if (pair.key.equals(key)) {
                return pair.value;
            }
        }
        throw new NoSuchElementException("Key not found");
    }

    @Override
    public ValueType remove(KeyType key) throws NoSuchElementException {
        if (key == null) {
            throw new NullPointerException("Key cannot be null");
        }
        int index = getIndex(key);
        if (table[index] == null) {
            throw new NoSuchElementException("Key not found");
        }
        for (Pair pair : table[index]) {
            if (pair.key.equals(key)) {
                ValueType val = pair.value;
                table[index].remove(pair);
                size--;
                return val;
            }
        }
        throw new NoSuchElementException("Key not found");
    }

    @Override
    public void clear() {
        for (int i = 0; i < getCapacity(); i++) {
            table[i] = null;
        }
        size = 0;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public int getCapacity() {
        return (table != null) ? table.length : 0;
    }
    /**
     * Test for verifying that a new HashtableMap initializes with size 0.
     */
    @Test
    public void testInitialSize() {
        HashtableMap<String, String> map = new HashtableMap<>();
        assert map.getSize() == 0 : "Initial size should be zero.";
    }

    /**
     * Test for inserting a key-value pair and checking if containsKey returns true.
     */
    @Test
    public void testInsertAndContainsKey() {
        HashtableMap<Integer, String> map = new HashtableMap<>();
        // Assume put is correctly implemented later
        map.put(1, "One");
        assert map.containsKey(1) : "Map should contain key 1 after insertion.";
    }

    /**
     * Test for retrieving a value for a key that exists.
     */
    @Test
    public void testGetExistingKey() {
        HashtableMap<String, Integer> map = new HashtableMap<>();
        map.put("apple", 5);
        // Assuming get is fully implemented later
        Integer value = map.get("apple");
        assert value != null && value.equals(5) : "Value for key 'apple' should be 5.";
    }

    /**
     * Test for removing a key and ensuring the key no longer exists.
     */
    @Test
    public void testRemoveKey() {
        HashtableMap<Integer, String> map = new HashtableMap<>();
        map.put(42, "Answer");
        String removedValue = map.remove(42);
        assert removedValue.equals("Answer") : "Removed value should be 'Answer'.";
        assert !map.containsKey(42) : "Key 42 should not be present after removal.";
    }

    /**
     * Test for the capacity method returns the correct initial capacity.
     */
    @Test
    public void testGetCapacity() {
        HashtableMap<String, String> map = new HashtableMap<>(128);
        assert map.getCapacity() == 128 : "Capacity should be 128.";
    }    
}
