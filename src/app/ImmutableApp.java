package app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImmutableApp {
    public static void main(String[] args) {
        List<String> one = Collections.singletonList("Satu");
        List<String> empty = Collections.emptyList();

        // implement mutable
        List<String> mutable = new ArrayList<>();

        mutable.add("Dandi");
        mutable.add("Cimi");

        // implement immutable
        List<String> immutable = Collections.unmodifiableList(mutable);

        List<String> elements = List.of("Dandi", "Cimi");
//        elements.add("CC");
    }

}
