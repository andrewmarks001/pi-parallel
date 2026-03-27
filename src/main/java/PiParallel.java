

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;

public class PiParallel {
    public static void main(String[] args) throws InterruptedException {
        final int DIGITS = 1000;

        // Build shuffled tasks
        ArrayList<Integer> positions = new ArrayList<>(DIGITS);
        for (int i = 1; i <= DIGITS; i++) positions.add(i);
        Collections.shuffle(positions);

        TaskQueue queue = new TaskQueue();
        for (int p : positions) queue.add(p);

        ResultTable results = new ResultTable();
        AtomicInteger completed = new AtomicInteger(0);

        int cores = Runtime.getRuntime().availableProcessors();
        Worker[] workers = new Worker[cores];

        long start = System.nanoTime();

        for (int i = 0; i < cores; i++) {
            workers[i] = new Worker(queue, results, completed);
            workers[i].start();
        }
        for (Worker w : workers) w.join();

        long elapsedNanos = System.nanoTime() - start;

        // Print Pi
        StringBuilder sb = new StringBuilder();
        sb.append("3.");
        for (int i = 1; i <= DIGITS; i++) sb.append(results.getDigit(i));

        System.out.println();
        System.out.println(sb);
        System.out.printf("Time: %.3f s%n", elapsedNanos / 1_000_000_000.0);
    }
}