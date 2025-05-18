package ui.tools;

import ui.gui.StaffEditor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Represents a tool to delete the last note
 */
public class DeleteTool extends Tool {

    public DeleteTool(StaffEditor editor, JComponent parent) {
        super(editor, parent, "Delete Last Note");
    }

    // MODIFIES: this
    // EFFECTS:  constructs a new listener object which is added to the JButton
    @Override
    protected void addListener() {
        button.addActionListener(new DeleteToolClickHandler());
    }

    private class DeleteToolClickHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            editor.removeFromSheet();
            editor.repaint();
        }
    }
}

