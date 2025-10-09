# HashtableMap

Java implementation of a hash table map using **separate chaining** with `LinkedList`s to handle collisions.

- **Generic types:** `KeyType`, `ValueType`  
- **Collision handling:** Separate chaining with `LinkedList<Pair>`  
- **Automatic resizing** based on load factor  
- **Core operations:** `put`, `get`, `remove`, `containsKey`, `clear`, `getSize`, `getCapacity`  
- **Unit tests:** Included (JUnit 5 style) demonstrating basic usage  

---

## Key Components

### **Pair (inner class)**
- Stores a key-value pair.

### **Constructors**
- `HashtableMap()`: default capacity = 64  
- `HashtableMap(int capacity)`: user-specified initial capacity

### **Hashing & Indexing**
- `getIndex(KeyType key)`: computes index using `key.hashCode()` and table capacity.

### **Resizing**
- `resize()`: doubles capacity and re-inserts existing entries when load factor ≥ 0.8.

### **Core Operations**
- `put(KeyType key, ValueType value)`  
  - Throws `IllegalArgumentException` if key already exists  
  - Prohibits null keys (`NullPointerException`)  
  - Resizes when load factor threshold (0.8) is reached
- `containsKey(KeyType key)`  
- `get(KeyType key)`  
  - Throws `NoSuchElementException` if key not found or null key
- `remove(KeyType key)`  
  - Throws `NoSuchElementException` if key not found or null key
- `clear()` – removes all entries  
- `getSize()` – current number of entries  
- `getCapacity()` – current array capacity  

---

## Design Notes

- Load factor threshold is **0.8**; table doubles in size when exceeded.  
- **Null keys are not allowed.**  
- Inserting a duplicate key throws `IllegalArgumentException` to enforce uniqueness.  
- `get` and `remove` operations throw `NoSuchElementException` if the key is absent.  
- Internal storage: array of `LinkedList<Pair>`, buckets initialized on demand.

---

## Tests (JUnit 5 style)

- `testInitialSize` – verifies new map starts with size 0  
- `testInsertAndContainsKey` – verifies insertion and `containsKey`  
- `testGetExistingKey` – verifies retrieval of an existing key  
- `testRemoveKey` – verifies removal and absence afterward  
- `testGetCapacity` – verifies custom capacity is respected  

> **Note:** Tests assume `put` and `get` are fully implemented. Some comments indicate areas for completion in broader project context.

---

## Build & Run

1. Ensure Java (JDK 8+) is installed.  
2. If using Maven/Gradle, ensure **JUnit 5** dependencies are configured.  
3. Compile the project.  
4. Run tests (e.g., `mvn test` or `gradle test`).  
