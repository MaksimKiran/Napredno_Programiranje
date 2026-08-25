package Threads_Intro;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

class Counter extends Thread {
    public static int COUNTER = 0;
    static Semaphore semaphore = new Semaphore(1);

    public Counter() {

    }

    @Override
    public void run() {
        try {
            increment();
        } catch (InterruptedException e){
            e.printStackTrace();
        }
    }

    public void increment() throws InterruptedException {
        semaphore.acquire(1);
        for (int i = 0; i < 1000; i++) {
            COUNTER++;
        }
        semaphore.release(1);
    }
}

public class SharedCounter {
    public static void main(String[] args) {
        List<Counter> counters = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            counters.add(new Counter());
        }

        counters.forEach(Counter::start);

        for (Counter counter : counters) {
            try {
                counter.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(Counter.COUNTER);
    }
}
