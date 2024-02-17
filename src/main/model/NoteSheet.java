package model;

import java.util.ArrayList;
import java.util.List;

public class NoteSheet {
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
    }

    // MODIFIES: this
    // EFFECTS: removes the most recent note from the staff and returns it
    public Note removeNote() {
        Note n = this.staff.get(currentMeasureNum).removeNote();
        if (this.staff.get(currentMeasureNum).getNumNotes() == 0) {
            currentMeasureNum = Math.max(currentMeasureNum - 1, 0);
        }
        return n;
    }

    // MODIFIES: this
    // EFFECTS: increases the volumes of all notes in a given measure
    public void increaseVolume(int measureNum) {
        this.staff.get(measureNum).increaseVolumes();
    }

    // MODIFIES: this
    // EFFECTS: decreases the volumes of all notes in a given measure
    public void decreaseVolume(int measureNum) {
        this.staff.get(measureNum).decreaseVolumes();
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
}
