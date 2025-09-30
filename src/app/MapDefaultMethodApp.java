package app;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class MapDefaultMethodApp {
    public static void main(String[] args) {

        Map<String, String> map =  new HashMap<>();
        map.put("Dandi", "Dandi Value");
        map.put("Irwanto", "Irwanto Value");
        map.put("Java", "Java Value");

        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + ": " + value);
            }
        });
    }
}
