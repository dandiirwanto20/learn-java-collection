package app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsApp {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.addAll(List.of("Dandi", "Irwanto", "Learn", "Java"));

        System.out.println(list);

        // reserve list data
        Collections.reverse(list);
        System.out.println(list);

        // Suffle list data
        Collections.shuffle(list);
        System.out.println(list);
    }
}
