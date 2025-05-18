package ui.tools;

import model.Note;
import ui.gui.StaffEditor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Represents a tool to modify the last note's pitch (sharp/flat)
 */
public class ModifyLastNoteTool extends Tool {

    public ModifyLastNoteTool(StaffEditor editor, JComponent parent) {
        super(editor, parent, "Modify Last Note");
    }

    // MODIFIES: this
    // EFFECTS:  constructs a new listener object which is added to the JButton
    @Override
    protected void addListener() {
        button.addActionListener(new SharpFlatToolClickHandler());
    }

    private class SharpFlatToolClickHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String[] options = {"Sharp (+1)", "Flat (-1)"};
            int choice = JOptionPane.showOptionDialog(null,
                    "Modify last note:",
                    "Sharp/Flat",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (choice != JOptionPane.CLOSED_OPTION) {
                Note lastNote = editor.getCurrentSheet().getNoteSheet().removeNote();
                if (lastNote != null) {
                    int newPitch = lastNote.getPitch() + (choice == 0 ? 1 : -1);
                    if (newPitch >= 1 && newPitch <= 20) {
                        Note modifiedNote = new Note(newPitch, lastNote.getLength());
                        editor.getCurrentSheet().addNote(modifiedNote);
                        editor.repaint();
                    } else {
                        // If the new pitch is out of range, add the original note back
                        editor.getCurrentSheet().addNote(lastNote);
                    }
                }
            }
        }
    }
} 