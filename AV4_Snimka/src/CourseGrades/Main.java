package CourseGrades;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    static class Student implements Comparable<Student>{
        private String firstName;
        private String lastName;
        private int exam1;
        private int exam2;
        private int exam3;
        private char grade;

        public Student(String firstName, String lastName, int exam1, int exam2, int exam3) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.exam1 = exam1;
            this.exam2 = exam2;
            this.exam3 = exam3;

            if (totalPoints() >= 90) {
                this.grade = 'A';
            } else if (totalPoints() >= 80) {
                this.grade = 'B';
            } else if (totalPoints() >= 70) {
                this.grade = 'C';
            } else if (totalPoints() >= 60) {
                this.grade = 'D';
            } else this.grade = 'F';
        }

        public Student(String line) {
            String[] parts = line.split(":");
            this.firstName = parts[0];
            this.lastName = parts[1];
            this.exam1 = Integer.parseInt(parts[2]);
            this.exam2 = Integer.parseInt(parts[3]);
            this.exam3 = Integer.parseInt(parts[4]);

            if (totalPoints() >= 90) {
                this.grade = 'A';
            } else if (totalPoints() >= 80) {
                this.grade = 'B';
            } else if (totalPoints() >= 70) {
                this.grade = 'C';
            } else if (totalPoints() >= 60) {
                this.grade = 'D';
            } else this.grade = 'F';
        }

        @Override
        public String toString() {
            return String.format("%s %s %c", lastName, firstName, grade);
        }

        public double totalPoints() {
            return 0.25 * exam1 + 0.3 * exam2 + 0.45 * exam3;
        }

        @Override
        public int compareTo(Student o) {
            return Character.compare(this.grade, o.grade);
        }

        public String printDetailedInformation() {
            return String.format("%s %s %d %d %d %.2f %c", lastName, firstName, exam1, exam2, exam3, totalPoints(), grade);
        }
    }

    public static void printToStandardOut(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        bufferedReader.lines()
                .map(Student::new)
                .sorted()
                .forEach(System.out::println);
    }

    public static void populateCourse(InputStream inputStream, List<Student> course){
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        bufferedReader.lines()
                .map(Student::new)
                .forEach(course::add);
    }

    public static void writeToFile(OutputStream outputStream, List<Student> course) {
        PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(outputStream));
        course.stream().forEach(s -> printWriter.println(s.printDetailedInformation()));
        printWriter.close();
    }

    public static void main(String[] args) throws FileNotFoundException {
        File readFile = new File("C:\\Users\\Maksi\\Master Folder\\FINKI\\Treta Godina\\Human-computer Interaction Desgin\\Students.txt");
        printToStandardOut(new FileInputStream(readFile));

        List<Student> course = new ArrayList<>();
        populateCourse(new FileInputStream(readFile), course);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the absolute path of the write file: ");
        String writePath = scanner.nextLine();
        File writeFile = new File(writePath);
        writeToFile(new FileOutputStream(writeFile), course);

        int numA = 0, numB = 0, numC = 0, numD = 0, numF = 0;

        for (Student s : course){
            if (s.grade == 'A'){
                numA++;
            } else if (s.grade == 'B'){
                numB++;
            } else if (s.grade == 'C'){
                numC++;
            } else if (s.grade == 'D'){
                numD++;
            } else {
                numF++;
            }
        }

        System.out.printf("A -> %d \n", numA);
        System.out.printf("B -> %d \n", numB);
        System.out.printf("C -> %d \n", numC);
        System.out.printf("D -> %d \n", numD);
        System.out.printf("F -> %d \n", numF);



    }
}
