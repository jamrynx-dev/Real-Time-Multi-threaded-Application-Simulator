import java.util.LinkedList;
import java.util.Queue;

public class CustomSemaphore {

    private int value;
    private Queue<Thread> queue = new LinkedList<>();

    public CustomSemaphore(int value) {
        this.value = value;
    }

    public synchronized void lock() throws InterruptedException {

        Thread current = Thread.currentThread();
        queue.add(current);

        while (queue.peek() != current || value == 0) {
            wait();
        }

        queue.poll(); // remove self
        value--;
    }

    public synchronized void unlock() {
        value++;
        notifyAll(); // wake everyone → next in queue proceeds
    }
}