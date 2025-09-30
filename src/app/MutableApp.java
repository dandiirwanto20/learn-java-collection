package app;

import app.data.Person;

import java.util.List;

public class MutableApp {
    public static void main(String[] args) {

        Person person = new Person("Dand");

        person.addHobby("Game");
        person.addHobby("Sports");
        person.addHobby("Coding");

        doSomethingWithHobbies(person.getHobbies());

        for (var hobby : person.getHobbies()) {
            System.out.println(hobby);
        }
    }


    public static void doSomethingWithHobbies(List<String> hobbies) {
        hobbies.add("Bukan Hobby");  // ini yang menjadi salah
    }
}
