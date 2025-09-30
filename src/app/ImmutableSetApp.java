package app;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ImmutableSetApp {
    public static void main(String[] args) {

        // membuat immutable set kosong
        Set<String> empty = Collections.emptySet();
        // membuat immutable set berisi 1 element
        Set<String> one = Collections.singleton("Dand");

        Set<String> mutable = new HashSet<>();

        mutable.add("Dand");
        mutable.add("Cimi");

        // mengubah mutable di atas menjadi immutable
        Set<String> immutable = Collections.unmodifiableSet(mutable);

        // membuat immutable set dari element-element
        Set<String> set = Set.of("Dand", "Cimi");

        set.add("Cimo"); // error
        set.remove("Dand"); // error

    }
}
