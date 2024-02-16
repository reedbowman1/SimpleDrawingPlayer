package model;

public class Note {
    private int pitch;
    private NoteLength length;
    private int volume;

    public enum NoteLength {
        WHOLE,
        DOTTED_HALF,
        HALF,
        DOTTED_QUARTER,
        QUARTER,
        DOTTED_EIGHTH,
        EIGHTH,
        SIXTEENTH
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
