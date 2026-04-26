/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jam1n
 */
import java.util.concurrent.Semaphore;

public class SharedResource {

    private Semaphore sem;
    private SimulatorUI ui;

    public SharedResource(SimulatorUI ui, int permits) {
        this.ui = ui;
        this.sem = new Semaphore(permits);
    }

    // Semaphore synchronization
    public void useResource(int id) {
        boolean acquired = false;

        try {
            ui.updateThreadState(id, "BLOCKED");
            ui.log("Thread " + id + " waiting for semaphore");

            sem.acquire();
            acquired = true;

            ui.updateThreadState(id, "RUNNING");
            ui.log("Thread " + id + " acquired semaphore");

            Thread.sleep(2000);

        } catch (InterruptedException e) {
            ui.log("Thread " + id + " interrupted");

        } finally {
            if (acquired) {
                ui.log("Thread " + id + " released semaphore");
                sem.release();
            }
        }
    }

    // Monitor synchronization
    public synchronized void useMonitorResource(int id) {
        try {
            ui.updateThreadState(id, "BLOCKED");
            ui.log("Thread " + id + " waiting for monitor");

            ui.updateThreadState(id, "RUNNING");
            ui.log("Thread " + id + " entered monitor");

            Thread.sleep(2000);

        } catch (InterruptedException e) {
            ui.log("Thread " + id + " interrupted");
        }

        ui.log("Thread " + id + " exited monitor");
    }
}