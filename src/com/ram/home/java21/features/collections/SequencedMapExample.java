package com.ram.home.java21.features.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SequencedMap;

public class SequencedMapExample {
    static void main() {
        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.put("Alice", 90);
        scores.put("Bob", 85);
        scores.putFirst("Zara", 95); // Inserts at start (or repositions if key exists)

        System.out.println(scores.firstEntry()); // Zara=95
        System.out.println(scores.lastEntry());  // Bob=85

        Map.Entry<String, Integer> removed = scores.pollLastEntry();
        System.out.println(removed); // Bob=85



        System.out.println(scores.reversed().sequencedKeySet()); // [Alice, Zara]

        scores.reversed().sequencedKeySet().forEach(System.out::println);
    }
}
