import java.util.*;
import java.util.concurrent.locks.*;

public class ReadMostlyCache<K, V> {
    private final Map<K, V> cache = new HashMap<>();
    private final ReadWriteLock rwLock = new ReentrantReadWriteLock();
    private final Lock readLock = rwLock.readLock();
    private final Lock writeLock = rwLock.writeLock();

    public V get(K key) {
        readLock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " reading " + key);
            return cache.get(key);
        } finally {
            readLock.unlock();
        }
    }

    public void put(K key, V value) {
        writeLock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " writing " + key + " = " + value);
            cache.put(key, value);
        } finally {
            writeLock.unlock();
        }
    }

    public void printCache() {
        readLock.lock();
        try {
            System.out.println("Current cache: " + cache);
        } finally {
            readLock.unlock();
        }
    }

    public static void main(String[] args) {
        ReadMostlyCache<String, String> cache = new ReadMostlyCache<>();

        Thread writer = new Thread(() -> {
            cache.put("A", "Apple");
            cache.put("B", "Banana");
        }, "Writer");

        Thread reader1 = new Thread(() -> {
            cache.get("A");
            cache.get("B");
        }, "Reader-1");

        Thread reader2 = new Thread(() -> {
            cache.get("A");
        }, "Reader-2");

        writer.start();
        reader1.start();
        reader2.start();
    }
}
