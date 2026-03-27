

import java.util.LinkedList;

public class TaskQueue {
    private final LinkedList<Integer> q = new LinkedList<>();


    public synchronized void add(int task) {
        q.addLast(task);
    }


    public synchronized Integer poll() {
        return q.isEmpty() ? null : q.removeFirst();
    }

    public synchronized int size() {
        return q.size();
    }
}