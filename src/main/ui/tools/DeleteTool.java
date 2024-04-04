package ui.tools;

import ui.gui.StaffEditor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Represents a tool to remove a Note to a GUI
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

        // EFFECTS: sets active tool to the delete tool
        //          called by the framework when the tool is clicked
        @Override
        public void actionPerformed(ActionEvent e) {
            editor.removeFromSheet();
            editor.repaint();
        }
    }
}

