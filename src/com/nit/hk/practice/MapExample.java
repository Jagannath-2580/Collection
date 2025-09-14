package com.nit.hk.practice;

import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        // Creating a HashMap
        Map<Integer, String> map = new HashMap<>();
        
        // Adding key-value pairs to the map
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");

        // Accessing a value using its key
        System.out.println("Value for key 2: " + map.get(2));

        // Checking if a key exists
        System.out.println("Map contains key 3: " + map.containsKey(3));

        // Removing a key-value pair
        map.remove(1);

        // Iterating over the map
        System.out.println("Key-Value pairs:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Printing all keys
        System.out.println("Keys: " + map.keySet());

        // Printing all values
        System.out.println("Values: " + map.values());
    }
}

