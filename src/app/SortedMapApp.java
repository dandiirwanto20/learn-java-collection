package app;

import java.util.Collections;
import java.util.Comparator;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapApp {
    public static void main(String[] args) {
        // set comparator with anonim func
        Comparator<String> stringComparator = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o2.compareTo(o1);
            }
        };

        SortedMap<String, String> sortedMap = new TreeMap<>(stringComparator);

        // menambahkan data atau update menggunakan put
        sortedMap.put("Dandi", "Dandi");
        sortedMap.put("Joko", "Joko");
        sortedMap.put("Cimi", "Cimi");

        for (var key : sortedMap.keySet()) {
            System.out.println(key);
        }

        /**
         * Output: without comparator
         * Cimi
         * Dandi
         * Joko
         * ============================
         * Note: sortedMap ini akan secara otomatis mengurutkan data
         **/

        SortedMap<String, String> empty = Collections.emptySortedMap();
        SortedMap<String, String> immutable = Collections.unmodifiableSortedMap(sortedMap);

        // immutable.put("Dono", "Dono"); -> Error
    }
}
