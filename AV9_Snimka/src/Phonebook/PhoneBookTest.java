package Phonebook;

import java.util.*;

class Contact implements Comparable<Contact> {
    private String name;
    private String number;

    public Contact(String name, String number) {
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contact contact = (Contact) o;
        return Objects.equals(number, contact.number);
    }

    @Override
    public int compareTo(Contact o) {
        Comparator<Contact> comparator = Comparator.comparing(Contact::getName).thenComparing(Contact::getNumber);
        return comparator.compare(this, o);
    }

    @Override
    public String toString() {
        return name + " " + number;
    }
}

class DuplicateNumberException extends Exception {
    public DuplicateNumberException(String number) {
        super(String.format("Duplicate number: %s", number));
    }
}

class PhoneBook {
    Set<Contact> allContacts;
    Map<String, Set<Contact>> contactsByNumberContainsSubstring;
    Map<String, Set<Contact>> contactsByName;

    public PhoneBook() {
        allContacts = new HashSet<>();
        contactsByNumberContainsSubstring = new HashMap<>();
        contactsByName = new TreeMap<>();
    }

    public void addContact(String name, String number) throws DuplicateNumberException {
        Contact contact = new Contact(name, number);
        if (allContacts.contains(contact)) {
            throw new DuplicateNumberException(number);
        }
        List<String> subs = generateSubstrings(number);
        for (String s : subs) {
            contactsByNumberContainsSubstring.putIfAbsent(s, new TreeSet<>());
            contactsByNumberContainsSubstring.get(s).add(contact);
        }
        allContacts.add(contact);
        contactsByName.putIfAbsent(name, new TreeSet<>());
        contactsByName.get(name).add(contact);
    }

    public void contactsByNumber(String number) {
        Set<Contact> contacts = contactsByNumberContainsSubstring.get(number);
        if (contacts==null){
            System.out.println("NOT FOUND");
            return;
        }
        contactsByNumberContainsSubstring.get(number).forEach(System.out::println);
    }

    public void contactsByName(String name) {
        Set<Contact> contacts = this.contactsByName.get(name);
        if (contacts == null) {
            System.out.println("NOT FOUND");
            return;
        }
        contacts.forEach(System.out::println);
    }

    public List<String> generateSubstrings(String number) {
        List<String> result = new ArrayList<>();
        for (int len = 3; len <= number.length(); len++) {       //length of substring
            for (int j = 0; j <= number.length() - len; j++) {
                result.add(number.substring(j, j + len));
            }
        }
        return result;
    }

}

public class PhoneBookTest {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; ++i) {
            String line = scanner.nextLine();
            String[] parts = line.split(":");
            try {
                phoneBook.addContact(parts[0], parts[1]);
            } catch (DuplicateNumberException e) {
                System.out.println(e.getMessage());
            }
        }
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            System.out.println(line);
            String[] parts = line.split(":");
            if (parts[0].equals("NUM")) {
                phoneBook.contactsByNumber(parts[1]);
            } else {
                phoneBook.contactsByName(parts[1]);
            }
        }
    }

}

// Вашиот код овде
