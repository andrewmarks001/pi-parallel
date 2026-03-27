

import java.util.concurrent.atomic.AtomicInteger;

public class Worker extends Thread {
    private final TaskQueue tasks;
    private final ResultTable results;
    private final AtomicInteger completed;

    public Worker(TaskQueue tasks, ResultTable results, AtomicInteger completed) {
        this.tasks = tasks;
        this.results = results;
        this.completed = completed;
    }

    @Override
    public void run() {
        while (true) {
            Integer pos = tasks.poll();
            if (pos == null) return;

            int digit = PiDigit.get1Digit(pos);
            results.putDigit(pos, digit);

            int done = completed.incrementAndGet();
            if (done % 10 == 0) {
                synchronized (System.out) {
                    System.out.print(".");
                    System.out.flush();
                }
            }
        }
    }
}