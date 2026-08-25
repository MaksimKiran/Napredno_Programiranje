package Set_And_Map_Introduction;

import java.util.*;

public class SetIntro {
    public static void main(String[] args){
        Set<Integer> treeIntSet = new TreeSet<>(Comparator.reverseOrder()); //elements in set MUST BE COMPARABLE

        for (int i=1;i<=10;i++){
            treeIntSet.add(i);
            treeIntSet.add(i);
        }

        System.out.println(treeIntSet);

        Set<Integer> hashIntSet = new HashSet<>();
        for (int i=1;i<=10;i++){
            hashIntSet.add(i);
            hashIntSet.add(i);
        }

        System.out.println(hashIntSet);

        Set<String> hashStringSet = new HashSet<>();
        hashStringSet.add("FINKI");
        hashStringSet.add("finki");
        hashStringSet.add("NP");
        hashStringSet.add("Napredno");

        System.out.println(hashStringSet);

        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("FINKI");
        linkedHashSet.add("finki");
        linkedHashSet.add("NP");
        linkedHashSet.add("Napredno");

        System.out.println(linkedHashSet);

        // All sets are used to avoid storing duplicates. That's the entire point.

        // TreeSet sorts in ascending order, they will always be sorted
        // - so the original order is always compromised (unless they're sorted
        // to begin with)

        // HashSet doesn't sort, but it doesn't guarantee preservation of order either.
        // To compensate, it has the fastest lookup, deletion and iteration time.

        // LinkedHashSet guarantees preservation of original order.
        // It's slightly slower than HashSet and has more overhead.

        // Methods:

        hashIntSet.add(2);
        hashIntSet.contains(5);
        hashIntSet.stream();
        hashIntSet.isEmpty();

    }
}
