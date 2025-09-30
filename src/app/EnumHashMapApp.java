package app;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Jika menggunakan enumMap sebagai key dapat
 * mengoptimalkan algoritma pendistribusian key
 * daripada menggunakan hashCode
 **/
public class EnumHashMapApp {
    public static enum Level {
        FREE, STANDARD, PREMIUM, VIP
    }

    public static void main(String[] args) {
        Map<Level, String> map = new EnumMap<Level, String>(Level.class);
        map.put(Level.FREE, "Dandi");
        map.put(Level.STANDARD, "Irwanto");

        for (var key : map.keySet()) {
            System.out.println(map.get(key));
        }
    }
}
