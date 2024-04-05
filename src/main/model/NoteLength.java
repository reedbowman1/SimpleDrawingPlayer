package model;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a length of a note from sixteenth to whole
 */
public enum NoteLength {
    WHOLE(1),
    DOTTED_HALF(2),
    HALF(3),
    DOTTED_QUARTER(4),
    QUARTER(5),
    DOTTED_EIGHTH(6),
    EIGHTH(7),
    SIXTEENTH(8);
    private final int value;
    private static final Map map = new HashMap<>();

    // EFFECTS: creates a NoteLength with a value
    NoteLength(int value) {
        this.value = value;
    }

    // MODIFIES: this
    // EFFECTS: maps values onto NoteLengths
    static {
        for (NoteLength noteLength : NoteLength.values()) {
            map.put(noteLength.value, noteLength);
        }
    }

    // EFFECTS: returns a NoteLength value based off of its corresponding int value
    public static NoteLength valueOf(int noteLength) {
        return (NoteLength) map.get(noteLength);
    }

    // EFFECTS: returns the numerical value of a NoteLength
    public int getValue() {
        return value;
    }
}
