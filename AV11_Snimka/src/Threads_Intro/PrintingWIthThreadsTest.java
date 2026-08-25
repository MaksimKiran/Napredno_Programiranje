package Threads_Intro;

import java.util.ArrayList;
import java.util.List;

class Printer extends Thread {
    int numberToPrint;

    public Printer(int numberToPrint) {
        this.numberToPrint = numberToPrint;
    }

    @Override
    public void run() {
        System.out.println(numberToPrint);
    }
}

public class PrintingWIthThreadsTest {
    public static void main(String[] args) {
        List<Thread> threads = new ArrayList<>();

        int n = 100;
        for (int i=0; i<= n; i++) {
            threads.add(new Printer(i));
        }

        // Starts all threads
        threads.forEach(Thread::start);


        // Waits for the threads to end
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
