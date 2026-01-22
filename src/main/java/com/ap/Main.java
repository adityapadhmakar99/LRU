package com.ap;

import com.ap.cache.InMemoryCache;
import com.ap.evictionPolicy.LRUEvictionPolicy;

public class Main {
    public static void main(String[] args) {
        InMemoryCache<Integer, String> cache = new InMemoryCache<>(2, new LRUEvictionPolicy<>());
        cache.put(1, "A");
        cache.put(2, "B");
        cache.get(1);
        cache.put(3, "C");

        System.out.println(cache.get(2));//null
        System.out.println(cache.get(1));//A
    }
}