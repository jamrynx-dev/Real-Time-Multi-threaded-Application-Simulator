import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

    private CustomSemaphore sem;
    private SimulatorUI ui;

    // Queue for FIFO order (REAL PRINTER BEHAVIOR)
    private Queue<Integer> queue = new LinkedList<>();

    // Monitor condition
    private boolean available = true;

    public SharedResource(SimulatorUI ui, int permits) {
        this.ui = ui;
        this.sem = new CustomSemaphore(permits);
    }

    // ================= SEMAPHORE + QUEUE =================
    public void useSemaphoreResource(int id) {

        synchronized (this) {
            queue.add(id);
            ui.log("Printing Job " + id + " added to queue");
        }

        try {
            // WAIT UNTIL IT'S THIS JOB'S TURN
            synchronized (this) {
                while (queue.peek() != id) {
                    ui.updateThreadState(id, "BLOCKED");
                    ui.log("Printing Job " + id + " waiting (Queue)");
                    wait();
                }
            }

            // SEMAPHORE LOCK
            ui.log("Printing Job " + id + " waiting (Semaphore)");
            sem.lock();

            ui.updateThreadState(id, "RUNNING");
            ui.log("Printing Job " + id + " started printing (Semaphore)");

            // PRINT PAGES
            for (int i = 1; i <= 3; i++) {
                ui.log("Printing Job " + id + " printing page " + i);
                Thread.sleep(1000);
            }

            ui.log("Printing Job " + id + " finished printing (Semaphore)");

        } catch (InterruptedException e) {
            ui.log("Printing Job " + id + " interrupted");

        } finally {
            synchronized (this) {
                queue.poll(); // remove from queue
                ui.log("Printing Job " + id + " released printer");

                notifyAll(); // wake next job
            }

            sem.unlock();
        }
    }

    // ================= MONITOR + QUEUE =================
    public synchronized void useMonitorResource(int id) {

        queue.add(id);
        ui.log("Printing Job " + id + " added to queue");

        try {
            // WAIT FOR TURN + RESOURCE
            while (!available || queue.peek() != id) {
                ui.updateThreadState(id, "BLOCKED");
                ui.log("Printing Job " + id + " waiting (Monitor)");
                wait();
            }

            // ENTER MONITOR
            available = false;

            ui.updateThreadState(id, "RUNNING");
            ui.log("Printing Job " + id + " started printing (Monitor)");

            // PRINT
            for (int i = 1; i <= 3; i++) {
                ui.log("Printing Job " + id + " printing page " + i);
                Thread.sleep(1000);
            }

            ui.log("Printing Job " + id + " finished printing (Monitor)");

        } catch (InterruptedException e) {
            ui.log("Printing Job " + id + " interrupted (Monitor)");

        } finally {
            queue.poll();
            available = true;

            ui.log("Printing Job " + id + " released printer");

            notifyAll();
        }
    }
}