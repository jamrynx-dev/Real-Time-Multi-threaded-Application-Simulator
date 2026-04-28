public class SharedResource {

    private CustomSemaphore sem;
    private SimulatorUI ui;

    // for monitor
    private int availablePrinters;

    // ================= CONSTRUCTOR =================
    public SharedResource(SimulatorUI ui, int printers) {
        this.ui = ui;
        this.sem = new CustomSemaphore(printers); // semaphore printers
        this.availablePrinters = printers;        // monitor printers
    }

    // ================= SEMAPHORE (PRINTER SYSTEM) =================
    public void useSemaphoreResource(int id) {

        boolean locked = false;

        try {
            ui.updateThreadState(id, "BLOCKED");
            ui.log("Thread " + id + " waiting for printer (Semaphore)");

            // 🔒 request printer
            sem.lock();
            locked = true;

            ui.updateThreadState(id, "RUNNING");
            ui.log("Thread " + id + " started printing (Semaphore)");

            // simulate printing pages
            for (int i = 1; i <= 3; i++) {
                ui.log("Thread " + id + " printing page " + i);
                Thread.sleep(500);
            }

            ui.log("Thread " + id + " finished printing (Semaphore)");

        } catch (InterruptedException e) {
            ui.log("Thread " + id + " interrupted");

        } finally {
            if (locked) {
                ui.log("Thread " + id + " released printer (Semaphore)");

                // 🔓 release printer
                sem.unlock();
            }
        }
    }

    // ================= MONITOR (PRINTER SYSTEM) =================
    public synchronized void useMonitorResource(int id) {

        try {
            ui.updateThreadState(id, "BLOCKED");
            ui.log("Thread " + id + " waiting for printer (Monitor)");

            // wait until printer is available
            while (availablePrinters == 0) {
                wait();
            }

            // take printer
            availablePrinters--;

            ui.updateThreadState(id, "RUNNING");
            ui.log("Thread " + id + " started printing (Monitor)");
            ui.log("Printers left: " + availablePrinters);

            // simulate printing
            for (int i = 1; i <= 3; i++) {
                ui.log("Thread " + id + " printing page " + i);
                Thread.sleep(500);
            }

            ui.log("Thread " + id + " finished printing (Monitor)");

            // release printer
            availablePrinters++;

            ui.log("Thread " + id + " released printer (Monitor)");
            ui.log("Printers available: " + availablePrinters);

            // 🔔 wake ALL waiting threads (important)
            notifyAll();

        } catch (InterruptedException e) {
            ui.log("Thread " + id + " interrupted (Monitor)");
        }
    }
}