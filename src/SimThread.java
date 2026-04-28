import javax.swing.SwingUtilities;

public class SimThread implements Runnable {

    private int id;
    private SimulatorUI ui;
    private SharedResource resource;
    private boolean finished = false;

    public SimThread(int id, SimulatorUI ui, SharedResource resource) {
        this.id = id;
        this.ui = ui;
        this.resource = resource;
    }

    public boolean isFinished() {
        return finished;
    }

    private void updateState(String state) {
        SwingUtilities.invokeLater(() -> {
            ui.updateThreadState(id, state);
            ui.log("Thread " + id + " → " + state);
        });
    }

    @Override
    public void run() {
        try {
            updateState("READY");
            Thread.sleep(500);

            if (ui.getSyncType().equals("Semaphore")) {
                resource.useSemaphoreResource(id);
            } else {
                resource.useMonitorResource(id);
            }

            updateState("TERMINATED");

        } catch (InterruptedException e) {
                 updateState("BLOCKED");
        }
    }
}
