package com.ram.home.java21.features.collections;

import java.util.ArrayList;
import java.util.SequencedCollection;

public class SequencedCollectionExample {
    static void main() {
        SequencedCollection<String> tasks = new ArrayList<>();
        tasks.add("Draft spec");
        tasks.addLast("Code review");
        tasks.addFirst("Triage bugs");

        System.out.println(tasks.getFirst()); // Triage bugs
        System.out.println(tasks.getLast());  // Code review

        SequencedCollection<String> reversedTasks = tasks.reversed();
        System.out.println(reversedTasks); // [Code review, Draft spec, Triage bugs]

        tasks.addLast("Deploy");
        System.out.println(reversedTasks.getFirst()); // Deploy (live view)
    }
}