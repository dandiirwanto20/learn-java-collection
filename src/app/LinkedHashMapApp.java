package app;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LinkedHashMapApp {
    public static void main(String[] args) {
        /**
         * Ini digunakan ketika mementingkan
         * iterasi data map
         * case: ketika ingin memasukan data secara urut ke dalam map
         * rekomendasi menggunakan linkedhashmap ini
         **/

        Map<String,String> map = new LinkedHashMap<>();

        map.put("first", "Dandi");
        map.put("last", "Irwanto");
        map.put("middle", "Java");

        Set<String> keys = map.keySet();
        for (var key : keys) {
            System.out.println(key);
        }
    }
}
