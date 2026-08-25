package Threads_Intro;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Searcher extends Thread {
    int start;
    int end;
    int max;

    public Searcher(int start, int end) {
        this.start = start;
        this.end = end;
        max = ParallelizingMaximumElement.ARRAY[start];
    }

    public int getMax() {
        return max;
    }

    @Override
    public void run() {
        for (int i = start + 1; i < end; i++) {
            if (ParallelizingMaximumElement.ARRAY[i] > max) {
                max = ParallelizingMaximumElement.ARRAY[i];
            }
        }
    }
}

public class ParallelizingMaximumElement {
    static int SIZE = 1000000;
    static int NUM_SEARCHERS = 1000;
    static Random RANDOM = new Random();
    static int ARRAY[] = new int[SIZE];

    public static void main(String[] args) {

        for (int i = 0; i < SIZE; i++) {
            ARRAY[i] = RANDOM.nextInt(1000000);
        }

        List<Searcher> searchers = new ArrayList<>();

        int step = SIZE / NUM_SEARCHERS;
        for (int start = 0; start < SIZE; start += step) {
            int end = start + step;
            searchers.add(new Searcher(start, end));
        }

        searchers.forEach(Searcher::start);
        for (Searcher searcher : searchers) {
            try {
                searcher.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(searchers.stream()
                .mapToInt(Searcher::getMax)
                .max()
                .getAsInt());

    }
}
