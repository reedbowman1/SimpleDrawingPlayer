package ui.gui;

import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

import model.EventLog;
import model.Event;

/**
 * Represents a listener that monitors the actions performed on a window implemented upon
 */
public class StaffWindowListener implements WindowListener {

    public void windowClosing(WindowEvent e) {
        printLog(EventLog.getInstance());
    }

    private void printLog(EventLog el) {
        System.out.println("Event Log:\n");
        for (Event next : el) {
            System.out.println("- " + next.toString() + "\n");
        }
    }

    public void windowClosed(WindowEvent e) {
        // Default: Do nothing
    }

    public void windowOpened(WindowEvent e) {
        // Default: Do nothing
    }

    public void windowIconified(WindowEvent e) {
        // Default: Do nothing
    }

    public void windowDeiconified(WindowEvent e) {
        // Default: Do nothing
    }

    public void windowActivated(WindowEvent e) {
        // Default: Do nothing
    }

    public void windowDeactivated(WindowEvent e) {
        // Default: Do nothing
    }
}
