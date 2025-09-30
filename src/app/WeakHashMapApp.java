package app;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * Ini direkomendasikan untuk menyimpan data sementara atau cache pada memory
 **/


public class WeakHashMapApp {
    public static void main(String[] args) {
        Map<Integer, Integer> map = new WeakHashMap<>();

        for (int i = 0; i < 1_000_000; i++) {
            map.put(i, i);
        }

        // running garbage collection
        System.gc();

        System.out.println(map.size());
    }
}
