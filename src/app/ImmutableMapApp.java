package app;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapApp {
    public static void main(String[] args) {

        // implement empty map kosong
        Map<String, String> map = Collections.emptyMap();

        // singleton membuat map dengan satu jumlah key-value
        Map<String, String> singletonMap = Collections.singletonMap("firstName", "Dandi");

        // mutable map
        Map<String, String> mutable = new HashMap<>();
        mutable.put("firstName", "Dandi");

        // convert to immutable map with unmodifiableMap
        Map<String, String> immutable = Collections.unmodifiableMap(mutable);

        // convert map immutable one by one
        Map<String, String> name = Map.of(
                "firstName", "Dandi",
                "lastName", "Irwanto",
                "companyName", "CIMB",
                "petName", "Cimi"
        );

        // name.put("petName", "Cimo"); -> Error
    }
}
