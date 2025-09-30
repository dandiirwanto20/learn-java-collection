package app;

import app.data.Person;
import app.data.PersonComparator;

import java.util.Collections;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetApp {
    public static void main(String[] args) {
        // SortedSet<Person> people = new TreeSet<>(new PersonComparator()); // asc
        SortedSet<Person> people = new TreeSet<>(new PersonComparator().reversed()); // desc


        people.add(new Person("Dand"));
        people.add(new Person("Cimi"));
        people.add(new Person("Budi"));
        people.add(new Person("Cimo"));

        for (var person : people) {
            System.out.println(person.getName());
        }

        // implement immutable sortedset
        SortedSet<Person> sortedSet = Collections.unmodifiableSortedSet(people);
        sortedSet.add(new Person("Irwanto"));
    }
}
