package BinaryNumbers;

import java.io.*;
import java.util.Random;

public class BinaryNumbers {

    public static final String FILE_NAME = "binaryFile.dat";

    private static void generateFile(int n) throws IOException {
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
        Random random = new Random();

        for (int i=0; i<n; i++) {
            int nextRandom = random.nextInt(1000);
            objectOutputStream.writeInt(nextRandom);
        }

        objectOutputStream.flush();
    }

    public static double average() throws IOException {
        int count = 0;
        double sum = 0;
        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(FILE_NAME));

        try {
            while(true) {
                int number = objectInputStream.readInt();
                sum += number;
                count++;
            }
        } catch (EOFException e) {
            System.out.println("End of File was reached.");
        }

        return sum / count;

    }


    public static void main(String[] args) throws IOException {
        generateFile(1000);
        System.out.println("Average: " + average());
    }
}
