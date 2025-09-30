package app;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListApp {
    public static void main(String[] args) {

        // implement array list
        List<String> string = new ArrayList<>();

        // implement linked list
        // List<String> strings = new LinkedList<>();


        string.add("Dandi");
        string.add("Irwanto");

        string.set(0, "Cimi");

        string.remove(1);
        System.out.println(string.get(0));

        for (var value : string) {
            System.out.println(value);
        }

    }
}
