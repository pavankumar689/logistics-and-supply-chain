package com.optichain.logistics.inventory;

public class HashTable {

    private class HashEntry {
        int key;
        Product value;
        HashEntry next;

        public HashEntry(int key, Product value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private final HashEntry[] table;
    private final int capacity;
    private int size;

    public HashTable(int capacity) {
        this.capacity = capacity;
        this.table = new HashEntry[capacity];
        this.size = 0;
    }

   
    private int hash(int key) {
        // Use Math.abs to ensure the index is non-negative.
        return Math.abs(key % capacity);
    }

   
    public void put(int key, Product value) {
        int index = hash(key);
        HashEntry head = table[index];

        
        HashEntry current = head;
        while (current != null) {
            if (current.key == key) {
                current.value = value; 
                return;
            }
            current = current.next;
        }

        
        HashEntry newEntry = new HashEntry(key, value);
        newEntry.next = head;
        table[index] = newEntry;
        size++;
    }

    
    public Product get(int key) {
        int index = hash(key);
        HashEntry current = table[index];


        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    
    public Product remove(int key) {
        int index = hash(key);
        HashEntry current = table[index];
        HashEntry prev = null;

        
        while (current != null) {
            if (current.key == key) {
                
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }

       
        return null;
    }

    
    public int size() {
        return size;
    }
}