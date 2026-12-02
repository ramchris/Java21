package com.ram.home.java21.features.collections;

import java.util.LinkedHashSet;
import java.util.SequencedSet;

public class SequencedSetExample
{
    static void main() {
        SequencedSet<String> recentPages = new LinkedHashSet<>();
        recentPages.add("Home");
        recentPages.add("Pricing");
        recentPages.add("Docs");

// Moves "Home" to the end (most recently visited)
        recentPages.addLast("Home");

        System.out.println(recentPages);          // [Pricing, Docs, Home]
        System.out.println(recentPages.getFirst()); // Pricing
        System.out.println(recentPages.getLast());  // Home
        System.out.println(recentPages.reversed()); // [Home, Docs, Pricing]
    }
}
