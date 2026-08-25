package Set_And_Map_Introduction;

import com.sun.source.tree.Tree;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapIntro {



    public static void main(String[] args) {
        // Key must be comparable!
        // Avoids duplicate keys
        // Map is sorted by key, so complexity is:
        // Insertion: O(logn)
        // Deletion: O(logn)
        // Iteration: O(nlogn)

        Map<String, String> treeMap = new TreeMap<>();

        treeMap.put("FINKI", "FINKI");
        treeMap.put("FinKI", "Finki");
        treeMap.put("FINKI", "FINKI");
        treeMap.put("FINKI", "FINKI");
        treeMap.put("FINKI", "FINKI");

        // Key does NOT need to be Comparable
        // Avoids duplicate keys
        // Map has no guaranteed order (arbitrary, based on hash buckets)
        // Insertion: O(1) average
        // Deletion: O(1) average
        // Iteration: O(n)

        Map<String, String> hashMap = new HashMap<>();

        hashMap.put("FINKI", "FINKI");
        hashMap.put("FinKI", "Finki");
        hashMap.put("FINKI", "FINKI");
        hashMap.put("FINKI", "FINKI");
        hashMap.put("FINKI", "FINKI");

        // Key does NOT need to be Comparable
        // Avoids duplicate keys
        // Map is sorted by insertion order (maintains a doubly-linked list alongside the hash table)
        // Insertion: O(1) average
        // Deletion: O(1) average
        // Iteration: O(n)
        Map<String, String> linkedHashMap = new LinkedHashMap<>();

        linkedHashMap.put("FINKI", "FINKI");
        linkedHashMap.put("FinKI", "Finki");
        linkedHashMap.put("FINKI", "FINKI");
        linkedHashMap.put("FINKI", "FINKI");
        linkedHashMap.put("FINKI", "FINKI");

    }
}
