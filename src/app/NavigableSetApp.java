package app;

import java.util.Collections;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class NavigableSetApp {
    public static void main(String[] args) {
        NavigableSet<String> names =  new TreeSet<String>();
        names.addAll(Set.of("Dandi", "Irwanto", "Learn", "Java", "Cimi"));

        // Kalo mau reserve
        NavigableSet<String> nameReverse = names.descendingSet();

        // spesifik data dari depan (maksudnya mengambil data didepannya)
        NavigableSet<String> dandi = names.headSet("Dandi", true);

        // spesifik data dari belakang (mengambil data di belakangnya
        NavigableSet<String> dandiBelakang = names.tailSet("Dandi", true);

        for (var name : dandiBelakang) {
            System.out.println(name);
        }

        NavigableSet<String> immutable = Collections.unmodifiableNavigableSet(names);
        // immutable.add("Dan");
    }
}
