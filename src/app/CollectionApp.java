package app;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionApp {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();

        System.out.println("Add data");
        collection.add("Dandi");
        collection.add("Irwanto");
        collection.add("Cimi");
        collection.addAll(List.of("Dand", "Cimi"));

        System.out.println("Remove data");
        collection.remove("Irwanto");

        // collection.removeAll(List.of("Dand", "Cimi"));

        for (var value : collection) {
            System.out.println(value);
        }

        System.out.println("Check data");
        System.out.println(
            collection.contains("Dandi")
        );
        System.out.println(
            collection.containsAll(List.of("Dandi", "Cimi"))
        );
    }
}
