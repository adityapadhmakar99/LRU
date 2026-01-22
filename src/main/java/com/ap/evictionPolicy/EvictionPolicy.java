package com.ap.evictionPolicy;

public interface EvictionPolicy <K> {
    void keyAccessed(K Key);
    K evictKey();
}
