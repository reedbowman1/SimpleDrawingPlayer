package ui.tools;

import model.Note;
import model.NoteLength;
import ui.gui.StaffEditor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Represents a tool to add a Note to a GUI
 */
public class AddTool extends Tool {

    public AddTool(StaffEditor editor, JComponent parent) {
        super(editor, parent, "Add New Note");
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
            String input1 = JOptionPane.showInputDialog("Enter a pitch value (1-20): ");
            int pitch = Integer.parseInt(input1);
            String input2 = JOptionPane.showInputDialog("Enter a note length value (1 = whole 8 = sixteenth): ");
            int length = Integer.parseInt(input2);
            editor.addToSheet(new Note(pitch, NoteLength.valueOf(length)));
            editor.repaint();
        }
    }
}

