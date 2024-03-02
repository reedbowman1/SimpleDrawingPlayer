package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static model.Note.NoteLength.*;
import static org.junit.jupiter.api.Assertions.*;

public class NoteSheetTest {
    private NoteSheet ns;
    private Note whole;
    private Note dottedHalf;
    private Note quarter;
    private Note sixteenth;

    @BeforeEach
    public void setup() {
        ns = new NoteSheet(4);
        whole = new Note(5, WHOLE);
        dottedHalf = new Note(5, DOTTED_HALF);
        quarter = new Note(5, QUARTER);
        sixteenth = new Note(5, SIXTEENTH);
    }

    @Test
    public void TestConstructor() {
        assertEquals(4, ns.getTimeSignature());
    }

    @Test
    public void TestAddNoteOneNote() {
        ns.addNote(quarter);
        assertEquals(0, ns.getCurrentMeasureNum());
        assertEquals(1, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
    }

    @Test
    public void TestAddNoteMultipleNotesNoOverflow() {
        ns.addNote(quarter);
        ns.addNote(dottedHalf);
        assertEquals(0, ns.getCurrentMeasureNum());
        assertEquals(2, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
        assertEquals(16, ns.getStaff().get(ns.getCurrentMeasureNum()).getFilledBeats());
    }

    @Test
    public void TestAddNoteMultipleNotesOverflow() {
        ns.addNote(sixteenth);
        ns.addNote(sixteenth);
        ns.addNote(whole);
        assertEquals(1, ns.getCurrentMeasureNum());
        assertEquals(4, ns.getStaff().get(ns.getCurrentMeasureNum() - 1).getNumNotes());
        assertEquals(1, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
        assertEquals(2, ns.getStaff().get(ns.getCurrentMeasureNum()).getFilledBeats());
    }

    @Test
    public void TestRemoveNoteOneNote() {
        ns.addNote(sixteenth);
        assertEquals(0, ns.getCurrentMeasureNum());
        assertEquals(1, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
        assertEquals(SIXTEENTH, ns.removeNote().getLength());
        assertEquals(0, ns.getCurrentMeasureNum());
        assertEquals(0, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
    }

    @Test
    public void TestRemoveNoteMultipleNotesOneMeasure() {
        ns.addNote(sixteenth);
        ns.addNote(quarter);
        assertEquals(0, ns.getCurrentMeasureNum());
        assertEquals(2, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
        assertEquals(QUARTER, ns.removeNote().getLength());
        assertEquals(SIXTEENTH, ns.removeNote().getLength());
        assertEquals(0, ns.getCurrentMeasureNum());
        assertEquals(0, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
    }

    @Test
    public void TestRemoveNoteMultipleNotesMultipleMeasures() {
        ns.addNote(quarter);
        ns.addNote(whole);
        assertEquals(1, ns.getCurrentMeasureNum());
        assertEquals(1, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
        assertEquals(QUARTER, ns.removeNote().getLength());
        assertEquals(0, ns.getCurrentMeasureNum());
        assertEquals(DOTTED_HALF, ns.removeNote().getLength());
        assertEquals(QUARTER, ns.removeNote().getLength());
        assertEquals(0, ns.getCurrentMeasureNum());
        assertEquals(0, ns.getStaff().get(ns.getCurrentMeasureNum()).getNumNotes());
    }
}
