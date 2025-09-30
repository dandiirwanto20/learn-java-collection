package app;

import java.util.HashMap;
import java.util.Map;

public class HashMapApp {
    public static void main(String[] args) {
        // implement map have to param key and value
        Map<String, String> map = new HashMap<>();

        map.put("name.first", "Dand");
        map.put("name.last", "Irw");
        map.put("learn", "Java");


        System.out.println(map.get("name.first"));
        System.out.println(map.get("name.last"));
        System.out.println(map.get("learn"));

    }
}
