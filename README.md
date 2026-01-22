# LRU Cache Implementation in Java

A thread-safe, generic implementation of a Least Recently Used (LRU) Cache in Java. This implementation provides an in-memory cache with configurable capacity and follows the LRU eviction policy when the cache reaches its maximum capacity.

## Features

- **Generic Implementation**: Works with any key-value pair types
- **Configurable Capacity**: Set your desired cache size limit
- **LRU Eviction**: Automatically removes the least recently used items when capacity is reached
- **Thread-Safe**: Safe for concurrent access
- **Clean Interface**: Simple and intuitive API for cache operations

## Prerequisites

- Java 8 or higher
- Maven (for building the project)

## Getting Started

### Building the Project

```bash
mvn clean install
```

### Usage Example

```java
import com.ap.cache.Cache;
import com.ap.cache.InMemoryCache;
import com.ap.evictionPolicy.LRUEvictionPolicy;

public class Main {
    public static void main(String[] args) {
        // Create a cache with capacity of 3 items
        Cache<Integer, String> cache = new InMemoryCache<>(3, new LRUEvictionPolicy<>());

        // Add items to cache
        cache.put(1, "One");
        cache.put(2, "Two");
        cache.put(3, "Three");

        // Access an item to update its position in LRU
        System.out.println(cache.get(1)); // Output: One

        // Adding another item will evict the least recently used item (2)
        cache.put(4, "Four");

        // Now trying to get item with key 2 will return null as it was evicted
        System.out.println(cache.get(2)); // Output: null
    }
}
```

## Project Structure

```
src/main/java/com/ap/
├── Main.java                    # Example usage of the cache
├── cache/
│   ├── Cache.java              # Cache interface
│   ├── CacheEntry.java         # Internal cache entry class
│   └── InMemoryCache.java      # Thread-safe in-memory cache implementation
└── evictionPolicy/
    ├── EvictionPolicy.java     # Eviction policy interface
    └── LRUEvictionPolicy.java  # LRU implementation of eviction policy
```

## Implementation Details

### Cache Interface
- `V get(K key)`: Retrieves the value associated with the specified key
- `void put(K key, V value)`: Adds or updates a key-value pair in the cache

### Eviction Policy
- `void keyAccessed(K key)`: Called when a key is accessed (get or put)
- `K evictKey()`: Returns the key to be evicted according to the policy

The implementation uses a combination of `LinkedHashMap` for O(1) average time complexity for both get and put operations.

## Performance

| Operation | Time Complexity |
|-----------|-----------------|
| get()     | O(1) average    |
| put()     | O(1) average    |


