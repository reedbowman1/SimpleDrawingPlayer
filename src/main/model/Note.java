package model;

import java.util.HashMap;
import java.util.Map;

public class Note {
    private int pitch;
    private NoteLength length;
    private int volume;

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
        this.volume = 50;
    }

    // MODIFIES: this
    // EFFECTS: increases the volume by 5
    public void increaseVolume() {
        if (this.volume + 5 >= 100) {
            this.volume = 100;
        } else {
            this.volume += 5;
        }
    }

    // MODIFIES: this
    // EFFECTS: decreases the volume by 5
    public void decreaseVolume() {
        if (this.volume - 5 <= 0) {
            this.volume = 0;
        } else {
            this.volume -= 5;
        }
    }

    public int getPitch() {
        return pitch;
    }

    public int getVolume() {
        return volume;
    }

    public NoteLength getLength() {
        return length;
    }
}
