package OldestPerson;

import java.io.*;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    static class Person implements Comparable<Person>{
        private int age;
        private String name;

        public Person(int age, String name) {
            this.age = age;
            this.name = name;
        }

        public Person(String s) {
            String[] parts = s.split("\\s+");
            this.name = parts[0];
            this.age = Integer.parseInt(parts[1]);
        }

        @Override
        public int compareTo(Person o) {
            return Integer.compare(age, o.age);
        }

        @Override
        public String toString() {
            return String.format("Name: %s Age: %d", name, age).concat("\n");
        }
    }

    public static List<Person> sortByAgeFromData(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        return bufferedReader.lines()
                .map(Person::new)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("C:\\Users\\Maksi\\Master Folder\\FINKI\\Treta Godina\\Human-computer Interaction Desgin\\People.txt");
        List<Person> sorted = sortByAgeFromData(new FileInputStream(file));
        Collections.sort(sorted);
        System.out.println(sorted);

        System.out.printf("Oldest person is: %s", sorted.getLast().name);
    }
}
