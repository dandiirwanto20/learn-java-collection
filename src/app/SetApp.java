package app;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SetApp {
    public static void main(String[] args) {
        // mengurutkan data dari belakang
        // Set<String> names = new HashSet<>(); -> tidak menjamin data di urutkan sesuai dengan waktu kita menambahkan data
        Set<String> names = new LinkedHashSet<>(); // -> kebalikan dari HashSet
        names.add("Dandi");
        names.add("Cimi");
        names.add("Cimi");
        names.add("Den-o");
        names.add("Cimi");
        /*
        * Note: ketika ada data duplicate maka akan di hapus di pilih salah satu
        */

        // implement foreach
        for (var name : names) {
            System.out.println(name);
        }
    }
}
