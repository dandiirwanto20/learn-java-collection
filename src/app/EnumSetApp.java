package app;

import java.util.Arrays;
import java.util.EnumSet;

public class EnumSetApp {

    public static enum Gender {
        MALE, FEMALE, NOT_MENTION;
    }

    public static void main(String[] args) {
        // EnumSet<Gender> genders = EnumSet.allOf(Gender.class); // untuk mendapatkan semua enum data
        EnumSet<Gender> genders = EnumSet.of(Gender.MALE, Gender.FEMALE); // untuk mendapatkan semua enum data

        for (var gender : genders) {
            System.out.println(gender);
        }

        /**
         * SetEnum jarang digunakan karena dapat menggunakan langsung dalam arraylist
         */

        Gender[] values =  Gender.values();
        System.out.println(Arrays.toString(values)); // -> untuk mendapatkan semua data dari enum
    }
}
