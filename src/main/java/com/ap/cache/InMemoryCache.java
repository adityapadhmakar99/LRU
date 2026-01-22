package com.ap.cache;

import com.ap.evictionPolicy.EvictionPolicy;

import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCache<K, V> implements Cache<K, V> {
    private final int capacity;
    private final ConcurrentHashMap<K, CacheEntry<K, V>> store;
    private final EvictionPolicy<K> evictionPolicy;

    public InMemoryCache(int capacity, EvictionPolicy<K> evictionPolicy) {
        this.capacity = capacity;
        this.evictionPolicy = evictionPolicy;
        store = new ConcurrentHashMap<>();
    }

    @Override
    public V get(K key) {
        CacheEntry<K, V> cacheEntry = store.get(key);
        if (cacheEntry == null)
            return null;

        evictionPolicy.keyAccessed(key);
        return cacheEntry.value;
    }

    @Override
    public synchronized void put(K key, V value) {
        if (store.containsKey(key)) {
            store.put(key, new CacheEntry<>(key, value));
            evictionPolicy.keyAccessed(key);
            return;
        }

        if (store.size() >= capacity) {
            K evictKey = evictionPolicy.evictKey();
            store.remove(evictKey);
        }

        store.put(key, new CacheEntry<>(key, value));
        evictionPolicy.keyAccessed(key);
    }
}
