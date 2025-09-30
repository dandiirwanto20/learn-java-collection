package app;

import java.util.Collections;
import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapApp {
    public static void main(String[] args) {

        // map navigable untuk operasi matematika turunan dari sortedMap
        NavigableMap<String, String> navigableMap = new TreeMap<>();

        navigableMap.put("Eko", "Eko");
        navigableMap.put("Budi", "Budi");
        navigableMap.put("Joko", "Joko");

        for (var key :navigableMap.keySet()) {
            System.out.println(key);
        }

        // contoh implement func di navigablemap
        System.out.println(navigableMap.lowerKey("Eko"));
        System.out.println(navigableMap.higherKey("Eko"));
        // System.out.println(navigableMap.floorKey("Nugraha"));
        // System.out.println(navigableMap.ceilingKey("Nugraha"));

        NavigableMap<String, String> mapDesc = navigableMap.descendingMap();
        for (var key : mapDesc.keySet()) {
            System.out.println(key);
        }

        // convert mutable ke immutable
        NavigableMap<String, String> empty = Collections.emptyNavigableMap();
        NavigableMap<String, String> immutable = Collections.unmodifiableNavigableMap(mapDesc);

        // immutable.put("Eko", "Eko"); -> Error
    }
}
