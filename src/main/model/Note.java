package model;

import java.util.HashMap;
import java.util.Map;

public class Note {
    private int pitch;
    private NoteLength length;

    public enum NoteLength {
        WHOLE(1),
        DOTTED_HALF(2),
        HALF(3),
        DOTTED_QUARTER(4),
        QUARTER(5),
        DOTTED_EIGHTH(6),
        EIGHTH(7),
        SIXTEENTH(8);
        private int value;
        private static Map map = new HashMap<>();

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
    }

    // REQUIRES: length is [1,8]. pitch is [1,20]
    // EFFECTS: Creates a note with given pitch and length, default volume to 50
    public Note(int pitch, NoteLength length) {
        this.pitch = pitch;
        this.length = length;
    }

    public int getPitch() {
        return pitch;
    }

    public NoteLength getLength() {
        return length;
    }
}
