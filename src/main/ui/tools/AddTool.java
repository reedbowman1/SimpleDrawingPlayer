package ui.tools;

import model.NoteLength;
import ui.gui.StaffEditor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Represents a tool to select the duration for the next note to be added
 */
public class AddTool extends Tool {

    public AddTool(StaffEditor editor, JComponent parent) {
        super(editor, parent, "Select Duration");
    }

    // MODIFIES: this
    // EFFECTS:  constructs a new listener object which is added to the JButton
    @Override
    protected void addListener() {
        button.addActionListener(new DurationToolClickHandler());
    }

    private class DurationToolClickHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String[] options = {"Whole", "Dotted Half", "Half", "Dotted Quarter", 
                                "Quarter", "Dotted Eighth", "Eighth", "Sixteenth"};
            int choice = JOptionPane.showOptionDialog(null,
                    "Select note duration:",
                    "Note Duration",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[4]); // Default to Quarter note

            if (choice != JOptionPane.CLOSED_OPTION) {
                NoteLength duration = NoteLength.valueOf(choice + 1);
                editor.getCurrentSheet().setSelectedDuration(duration);
            }
        }
    }
}

