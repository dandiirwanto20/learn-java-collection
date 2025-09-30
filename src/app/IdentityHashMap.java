package app;

import java.util.Map;

public class IdentityHashMap {
    public static void main(String[] args) {

        Map<String, String> map = new java.util.IdentityHashMap<>();

        String key1 = "name.first";

        String name = "name";

        String dot =  ".";

        String first = "first";

        String key2 = name  + dot + first;

        System.out.println(key1.equals(key2));
        // reference equality -> maka akan false
        System.out.println(key1 == key2);

        map.put(key1, "Dandi");
        map.put(key2, "Dandi");

        // dianggap memiliki data berbeda ketika menggunakan IdentityHashMap
        // ketika menggunakan hashmap akan dibaca 1
        // jarang dipakai
        System.out.println(map.size());
    }
}
