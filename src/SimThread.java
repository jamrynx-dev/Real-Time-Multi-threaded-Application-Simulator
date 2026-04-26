/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jam1n
 */
//public class SimThread {
//    
//}
import javax.swing.SwingUtilities;

public class SimThread implements Runnable {

    private int id;
    private SimulatorUI ui;
    private SharedResource resource;

    public SimThread(int id, SimulatorUI ui, SharedResource resource) {
        this.id = id;
        this.ui = ui;
        this.resource = resource;
    }

    private void updateState(String state) {
        SwingUtilities.invokeLater(() -> {
            ui.updateThreadState(id, state);
            ui.log("Thread " + id + " → " + state);
        });
    }
    public void setResource(SharedResource resource) {
        this.resource = resource;
    }

    
    @Override
public void run() {
    try {
        updateState("READY");
        Thread.sleep(1000);

        String syncType = ui.getSyncType();

        if (syncType.equals("Monitor")) {
            resource.useMonitorResource(id);
        } else {
            resource.useResource(id);
        }

        updateState("WAITING");
        Thread.sleep(1000);

        updateState("TERMINATED");

    } catch (InterruptedException e) {
        updateState("BLOCKED");
    }
}
}