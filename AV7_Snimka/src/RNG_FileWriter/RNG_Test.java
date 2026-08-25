package RNG_FileWriter;

import java.io.*;
import java.util.Random;
import java.util.stream.IntStream;

public class RNG_Test {
    static class RNG_Writer{
        public static void fillFile(OutputStream outputStream, int n, int bound){
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(outputStream));
            Random random = new Random();
            IntStream.range(0, n).forEach(i -> printWriter.println(random.nextInt(bound)));
            printWriter.close();
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        File newFile = new File("Numbers.txt");
        RNG_Writer.fillFile(new FileOutputStream(newFile), 10000, 80000);
    }
}
