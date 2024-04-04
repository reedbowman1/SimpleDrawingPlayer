package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writeable;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a staff of music by holding a collection of measures.
 * Can hold an infinite amount of measures. Can be stored as a JSONObject
 * as a collection of notes and a time signature.
 */
public class NoteSheet implements Writeable {
    private int timeSignature;
    private ArrayList<Measure> staff;
    private int currentMeasureNum;

    // EFFECTS: creates a new object with set amount of measures.
    public NoteSheet(int beatsPerMeasure) {
        this.timeSignature = beatsPerMeasure;
        staff = new ArrayList<>();
        this.staff.add(new Measure(timeSignature));
        currentMeasureNum = 0;
    }

    // MODIFIES: this
    // EFFECTS: adds note to the staff after the most recent note
    public void addNote(Note n) {
        List<Note> remainders = this.staff.get(currentMeasureNum).addNote(n);
        if (remainders != null) {
            this.staff.add(new Measure(timeSignature));
            currentMeasureNum++;
            for (Note x : remainders) {
                this.staff.get(currentMeasureNum).addNote(x);
            }
        }

        EventLog.getInstance().logEvent(
                new Event("Added note with pitch: " + n.getPitch() + ", and length: " + n.getLength()));
    }

    // MODIFIES: this
    // EFFECTS: removes the most recent note from the staff and returns it
    public Note removeNote() {
        Note n = this.staff.get(currentMeasureNum).removeNote();
        if (this.staff.get(currentMeasureNum).getNumNotes() == 0) {
            currentMeasureNum = Math.max(currentMeasureNum - 1, 0);
            if (this.staff.size() > 1) {
                this.staff.remove(staff.size() - 1);
            }
        }

        EventLog.getInstance().logEvent(
                new Event("Removed note with pitch: " + n.getPitch() + ", and length: " + n.getLength()));
        return n;
    }

    // EFFECTS: returns the staff
    public List<Measure> getStaff() {
        return this.staff;
    }

    // EFFECTS: returns the current measure number
    public int getCurrentMeasureNum() {
        return this.currentMeasureNum;
    }

    // EFFECTS: returns the time signature
    public int getTimeSignature() {
        return timeSignature;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("timeSignature", timeSignature);
        json.put("notes", measuresToJson());
        return json;
    }

    // EFFECTS: returns all notes on the staff as a JSON Array
    private JSONArray measuresToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Measure m : staff) {
            for (Note n : m.getNotes()) {
                jsonArray.put(n.toJson());
            }
        }

        return jsonArray;
    }
}
