package model;

import org.json.JSONObject;
import persistence.Writeable;

/**
 * Represents a single note of music. Holds values for the pitch and duration
 * of the note. Can be stored as a JSONObject by condensing data.
 */
public class Note implements Writeable {
    private int pitch;
    private NoteLength length;

    // REQUIRES: length is [1,8]. pitch is [1,20]
    // EFFECTS: Creates a note with given pitch and length, default volume to 50
    public Note(int pitch, NoteLength length) {
        this.pitch = pitch;
        this.length = length;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("pitch", pitch);
        json.put("length", length.getValue());
        return json;
    }

    public int getPitch() {
        return pitch;
    }

    public NoteLength getLength() {
        return length;
    }
}
