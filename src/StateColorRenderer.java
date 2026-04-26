/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jam1n
 */
//public class StateColorRenderer {
//    
//}
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class StateColorRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        Component c = super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);

        String state = table.getValueAt(row, 1).toString();

        switch (state) {
            case "RUNNING":
                c.setBackground(Color.GREEN);
                break;

            case "READY":
                c.setBackground(Color.YELLOW);
                break;

            case "WAITING":
                c.setBackground(Color.CYAN);
                break;

            case "BLOCKED":
                c.setBackground(Color.ORANGE);
                break;

            case "TERMINATED":
                c.setBackground(Color.LIGHT_GRAY);
                break;

            default:
                c.setBackground(Color.WHITE);
        }

        return c;
    }
}
