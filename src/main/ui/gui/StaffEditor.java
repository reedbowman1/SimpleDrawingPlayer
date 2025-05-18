package ui.gui;

import model.NoteSheet;
import model.Note;
import ui.tools.*;

import javax.swing.*;
import java.awt.*;

import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Holds a SheetRender and controls administrative functions for
 *      the class: loading, saving, initializing buttons and messages.
 * CREDIT: CPSC 210 SimpleDrawingPlayer Class (for Tools and Graphics
 *      initialization)
 */
public class StaffEditor extends JFrame {

    public static final int WIDTH = 1000;
    public static final int HEIGHT = 350;
    private static final String JSON_STORE = "./data/notesheet.json";

    private SheetRenderer currentSheet;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    public StaffEditor() {
        super("Staff Editor");
        initializeGraphics();
    }

    // MODIFIES: this
    // EFFECTS: creates new SheetRenderer for currentSheet by prompting user for time signature
    private void createSheetRenderer() {
        String input = JOptionPane.showInputDialog("Enter a time signature (X/4): ");
        SheetRenderer sheetRenderer = new SheetRenderer(Integer.parseInt(input));
        this.currentSheet = sheetRenderer;
        
        // Create a scroll pane with horizontal scrolling
        JScrollPane scrollPane = new JScrollPane(sheetRenderer);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        
        add(scrollPane, BorderLayout.CENTER);
        validate();
    }

    // MODIFIES: this
    // EFFECTS:  draws the JFrame window where this StaffEditor will operate, and populates the tools to be used
    //           to manipulate this drawing
    private void initializeGraphics() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        createTools();
        createSheetRenderer();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        super.addWindowListener(new StaffWindowListener());
    }


    // MODIFIES: this
    // EFFECTS:  adds given Shape to currentDrawing
    public void addToSheet(Note n) {
        currentSheet.addNote(n);
    }

    // MODIFIES: this
    // EFFECTS:  removes given Shape from currentDrawing
    public void removeFromSheet() {
        currentSheet.removeNote();
    }

    // MODIFIES: this
    // EFFECTS:  a helper method which declares and instantiates all tools
    private void createTools() {
        JPanel toolArea = new JPanel();
        toolArea.setLayout(new GridLayout(0, 1));
        toolArea.setSize(new Dimension(0, 0));
        add(toolArea, BorderLayout.SOUTH);

        new DeleteTool(this, toolArea);
        new ModifyLastNoteTool(this, toolArea);
        new AddTool(this, toolArea);
        new SaveTool(this, toolArea);
        new LoadTool(this, toolArea);
    }

    // EFFECTS: saves currentSheet's NoteSheet to "notesheet.json"
    public void saveSheet() {
        try {
            jsonWriter = new JsonWriter(JSON_STORE);
            jsonWriter.open();
            jsonWriter.write(currentSheet.getNoteSheet());
            jsonWriter.close();
            JOptionPane.showMessageDialog(null, "Saved staff with time signature "
                    + currentSheet.getNoteSheet().getTimeSignature() + "/4 to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this, currentSheet
    // EFFECTS: loads saved sheet from "notesheet.json" into currentSheet
    public void loadSheet() {
        jsonReader = new JsonReader(JSON_STORE);
        try {
            NoteSheet ns = jsonReader.read();
            currentSheet.setNoteSheet(ns);
            repaint();
            JOptionPane.showMessageDialog(null,
                    "Loaded staff with time signature " + ns.getTimeSignature() + "/4 from " + JSON_STORE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Unable to read from file: " + JSON_STORE);
        }
    }

    public static void main(String... args) {
        new StaffEditor();
    }

    public SheetRenderer getCurrentSheet() {
        return currentSheet;
    }
}

