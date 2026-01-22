package com.ap.evictionPolicy;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LRUEvictionPolicy<K> implements EvictionPolicy<K> {
    private final LinkedHashSet<K> accessOrder = new LinkedHashSet<>();

    @Override
    public void keyAccessed(K key) {
        accessOrder.remove(key);
        accessOrder.add(key);
    }

    @Override
    public K evictKey() {
        Iterator<K> iterator = accessOrder.iterator();
        K lruKey = iterator.next();
        iterator.remove();
        return lruKey;
    }
}
