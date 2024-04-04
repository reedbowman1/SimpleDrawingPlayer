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

    NoteLength(int value) {
        this.value = value;
    }

    static {
        for (NoteLength noteLength : NoteLength.values()) {
            map.put(noteLength.value, noteLength);
        }
    }

    public static NoteLength valueOf(int noteLength) {
        return (NoteLength) map.get(noteLength);
    }

    public int getValue() {
        return value;
    }
}
