package model;

import java.util.ArrayList;
import java.util.List;
import model.Note.NoteLength;

import static model.Note.NoteLength.*;

public class Measure {
    private List<Note> notes;
    private int beats;
    private int filledBeats;

    // EFFECTS: Creates a new object with empty list
    public Measure(int beatsPerMeasure) {
        this.notes = new ArrayList<>();
        filledBeats = 0;
        beats = beatsPerMeasure * 4;
    }

    // MODIFIES: this
    // EFFECTS: adds given note to the list, returns note(s) of remainder if note fills measure, null if not
    public List<Note> addNote(Note n) {
        List<Note> remainders = null;
        if (this.beats == this.filledBeats) {
            remainders = new ArrayList<>();
            remainders.add(n);
        } else if (getNoteBeats(n) > this.beats - this.filledBeats) {
            remainders = new ArrayList<>();
            int beats = this.beats - this.filledBeats;
            int remBeats = getNoteBeats(n) - beats;
            for (NoteLength l : beatsToLength(beats)) {
                Note x = new Note(n.getPitch(), l);
                this.notes.add(x);
                filledBeats += getNoteBeats(x);
            }
            for (NoteLength l : beatsToLength(remBeats)) {
                remainders.add(new Note(n.getPitch(), l));
            }
        } else {
            this.notes.add(n);
            filledBeats += getNoteBeats(n);
        }
        return remainders;
    }

    // EFFECTS: returns the length(s) of a note given the beats, splits notes if necessary
    private List<NoteLength> beatsToLength(int beats) {
        List<NoteLength> lengths = new ArrayList<>();
        int remBeats = 0;
        while (((beats != 1 && beats != 3) && beats % 2 != 0) | beats == 10 | beats == 14) {
            beats -= 1;
            remBeats++;
        }
        lengths.add(getBeatsLength(beats));
        if (remBeats != 0) {
            lengths.add(getBeatsLength(remBeats));
        }
        return lengths;
    }

    // MODIFIES: this
    // EFFECTS: removes the last note from the measure and returns it
    public Note removeNote() {
        Note n = this.notes.remove(getNumNotes() - 1);
        filledBeats -= getNoteBeats(n);
        return n;
    }

    // MODIFIES: this
    // EFFECTS: increases the volume of each note in the measure
    public void increaseVolumes() {
        for (Note n : notes) {
            n.increaseVolume();
        }
    }

    // MODIFIES: this
    // EFFECTS: decreases the volume of each note in the measure
    public void decreaseVolumes() {
        for (Note n : notes) {
            n.decreaseVolume();
        }
    }

    // EFFECTS: returns the number of notes in the measure
    public int getNumNotes() {
        return this.notes.size();
    }

    public List<Note> getNotes() {
        return this.notes;
    }

    public int getFilledBeats() {
        return this.filledBeats;
    }

    // EFFECTS: returns the amount of 16th beats in a given note
    private int getNoteBeats(Note n) {
        switch (n.getLength()) {
            case WHOLE:
                return 16;
            case DOTTED_HALF:
                return 12;
            case HALF:
                return 8;
            case DOTTED_QUARTER:
                return 6;
            case QUARTER:
                return 4;
            case DOTTED_EIGHTH:
                return 3;
            case EIGHTH:
                return 2;
            case SIXTEENTH:
                return 1;
        }
        return -1;
    }

    // EFFECTS: returns the length of a note given beats that are note head values
    private NoteLength getBeatsLength(int b) {
        switch (b) {
            case 16:
                return WHOLE;
            case 12:
                return DOTTED_HALF;
            case 8:
                return HALF;
            case 6:
                return DOTTED_QUARTER;
            case 4:
                return QUARTER;
            case 3:
                return DOTTED_EIGHTH;
            case 2:
                return EIGHTH;
            case 1:
                return SIXTEENTH;
        }
        return null;
    }
}
