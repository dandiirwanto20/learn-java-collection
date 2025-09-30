package app;

import java.util.Arrays;
import java.util.List;

public class ArrayApp {
    public static void main(String[] args) {

        List<String> names = List.of("Dandi", "Irwanto", "Java", "Noe");

        Object[] objects =  names.toArray();
        Object[] strings =  names.toArray(new String[]{});

        System.out.println(Arrays.toString(objects));
        System.out.println(Arrays.toString(strings));
    }
}
