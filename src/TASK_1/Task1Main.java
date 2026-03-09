package TASK_1;

import java.util.*;

public class Task1Main {
    public static void main(String[] args){
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30, "New York"));
        people.add(new Person("Bob", 22, "London"));
        people.add(new Person("Charlie", 27, "Los Angeles"));
        people.add(new Person("Jacques", 69, "Paris"));

        people.sort(Comparator.comparingInt(Person::getAge));

        System.out.println("Sorted by age:");
        people.forEach(System.out::println);

        people.removeIf(p -> !p.getCity().equals("New York"));

        System.out.println("\nFiltered (only New York):");
        people.forEach(System.out::println);
    }
}
