package WordCount;

import java.io.*;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class WordCountTest {
    public static void readDataWithScanner(InputStream inputStream){
        int words = 0, lines = 0, chars = 0;

        Scanner scanner = new Scanner(inputStream);
        while(scanner.hasNextLine()){
            String line = scanner.nextLine();
            ++lines;
            words += line.split("\\s+").length;
            chars += line.length();
        }

        System.out.printf("Lines: %d, Words: %d, Chars: %d", lines, words, chars);

    }

    public static void readDataWithBufferedReader(InputStream inputStream) throws IOException {
        int words = 0, lines = 0, chars = 0;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

        String line;
        while((line = bufferedReader.readLine()) != null){
            ++lines;
            words += line.split("\\s+").length;
            chars += line.length();
        }

        System.out.printf("Lines: %d, Words: %d, Chars: %d", lines, words, chars);
    }

    public static void readBufferedReaderAndMapReduce(InputStream inputStream){
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

        LineCounter result = bufferedReader.lines()
                .map(line -> new LineCounter(line))
                .reduce(
                        new LineCounter(0, 0, 0),
                        (left, right) -> left.sum(right)
                );

        System.out.println(result);
    }

    public static void readDataWithBufferedReaderAndConsumer(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        int[] words = {0};
        int[] chars = {0};
        int[] lines = {0};

        bufferedReader.lines().forEach(s -> {
            lines[0]++;
            words[0] += s.split("\\s+").length;
            chars[0] += s.length();
        });

        System.out.printf("Lines: %d, Words: %d, Chars: %d", lines[0], words[0], chars[0]);


    }

    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\Maksi\\Master Folder\\FINKI\\Treta Godina\\Human-computer Interaction Desgin\\ЈАНУАРИ.txt");
        readDataWithScanner(new FileInputStream(file));
        System.out.println();
        readDataWithBufferedReader(new FileInputStream(file));
        System.out.println();
        readDataWithBufferedReaderAndConsumer(new FileInputStream(file));
    }
}
