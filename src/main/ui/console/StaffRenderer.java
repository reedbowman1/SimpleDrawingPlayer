package ui.console;

import model.Measure;
import model.NoteSheet;

/**
 * Renders the staff in ASCII for the console
 */
public class StaffRenderer {
    private NoteSheet noteSheet;

    // EFFECTS: saves the current noteSheet object in this object
    public StaffRenderer(NoteSheet noteSheet) {
        this.noteSheet = noteSheet;
    }

    // EFFECTS: prints out the staff in ascii
    public void render() {
        System.out.println("Time Signature = " + this.noteSheet.getTimeSignature() + "/4");
        for (int i = 12; i > 0; i--) {
            System.out.println(renderLine(i));
        }
    }

    // EFFECTS: returns a string representing the line of a staff
    private String renderLine(int line) {
        MeasureLineRenderer r = new MeasureLineRenderer(line);
        StringBuilder lineStr = new StringBuilder();
        for (Measure m : noteSheet.getStaff()) {
            for (String str : r.renderLine(m)) {
                lineStr.append(str);
            }
            lineStr.append(" | ");
            r.clearLine();
        }
        return lineStr.toString();
    }
}
