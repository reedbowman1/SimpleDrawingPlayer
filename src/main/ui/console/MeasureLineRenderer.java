package ui.console;

import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Renders lines and Notes for the console
 */
public class MeasureLineRenderer {
    private static final List<Integer> sharps = new ArrayList<>();
    private List<String> line;
    private int lineNumber;

    // EFFECTS: creates an object with empty line
    public MeasureLineRenderer(int lineNumber) {
        sharps.add(2);
        sharps.add(4);
        sharps.add(7);
        sharps.add(9);
        sharps.add(11);
        sharps.add(14);
        sharps.add(16);
        sharps.add(19);
        this.lineNumber = lineNumber;
        this.line = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: add each note to the given line if necessary, blank space if no note there
    public List<String> renderLine(Measure measure) {
        for (Note n : measure.getNotes()) {
            addNote(n);
        }
        return line;
    }

    // EFFECTS: returns whether the given line number is a line or space on the staff
    private String lineOrSpace(int lineNum) {
        if (lineNum == 1) {
            return "   ";
        } else if (lineNum % 2 == 0) {
            return "   ";
        } else {
            return "---";
        }
    }

    // MODIFIES: this
    // EFFECTS: adds note with correct note head to the line, or leaves it blank
    public void addNote(Note n) {
        if (((n.getPitch() == 20) && (lineNumber == 12)) | equalsLineNumber(n.getPitch())) {
            line.add(isSharp(n) + renderNoteHead(n));
        } else {
            line.add(lineOrSpace(lineNumber));
        }
    }

    // EFFECTS: returns true if the place of the number is equal to the current line number
    public boolean equalsLineNumber(int place) {
        if (place == 1 | place == 2) {
            return 1 == lineNumber;
        } else if (place == 3 | place == 4) {
            return 2 == lineNumber;
        } else if (place == 5) {
            return 3 == lineNumber;
        } else if (place == 6 | place == 7) {
            return 4 == lineNumber;
        } else if (place == 8 | place == 9) {
            return 5 == lineNumber;
        } else if (place == 10 | place == 11) {
            return 6 == lineNumber;
        } else if (place == 12) {
            return 7 == lineNumber;
        } else if (place == 13 | place == 14) {
            return 8 == lineNumber;
        } else if (place == 15 | place == 16) {
            return 9 == lineNumber;
        } else if (place == 17) {
            return 10 == lineNumber;
        } else {
            return 11 == lineNumber;
        }
    }

    // EFFECTS returns the correct note head based on note length
    public String renderNoteHead(Note n) {
        switch (n.getLength()) {
            case WHOLE:
                return "W ";
            case DOTTED_HALF:
                return "H.";
            case HALF:
                return "H ";
            case DOTTED_QUARTER:
                return "Q.";
            case QUARTER:
                return "Q ";
            case DOTTED_EIGHTH:
                return "E.";
            case EIGHTH:
                return "E ";
            case SIXTEENTH:
                return "S ";
        }
        return null;
    }

    // EFFECTS: returns a sharp character if note is sharp
    private String isSharp(Note n) {
        if (sharps.contains(n.getPitch())) {
            return "#";
        } else {
            return " ";
        }
    }

    // MODIFIES: this
    // EFFECTS: clears the strings on the line
    public void clearLine() {
        line = new ArrayList<>();
    }
}