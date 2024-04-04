package ui.tools;

import ui.gui.StaffEditor;

import javax.swing.*;

/**
 * Represents a tool button on a GUI
 */
public abstract class Tool {
    protected JButton button;
    protected StaffEditor editor;

    public Tool(StaffEditor editor, JComponent parent, String name) {
        this.editor = editor;
        createButton(parent, name);
        parent.add(button);
        addListener();
    }

    // MODIFIES: this
    // EFFECTS:  constructs a delete button which is then added to the JComponent (parent)
    //           which is passed in as a parameter
    protected void createButton(JComponent parent, String name) {
        button = new JButton(name);
        parent.add(button);
    }

    protected abstract void addListener();
}
