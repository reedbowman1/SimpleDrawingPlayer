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

    @Test
    public void TestIncreaseVolumeOneMeasureOnce() {
        ns.addNote(quarter);
        ns.addNote(sixteenth);
        assertEquals(50, sixteenth.getVolume());
        assertEquals(50, quarter.getVolume());
        ns.increaseVolume(0);
        assertEquals(55, sixteenth.getVolume());
        assertEquals(55, quarter.getVolume());
    }

    @Test
    public void TestIncreaseVolumeMultipleMeasuresOnce() {
        ns.addNote(whole);
        ns.addNote(dottedHalf);
        ns.addNote(quarter);
        Note nx = new Note(5, WHOLE);
        ns.addNote(nx);

        assertEquals(50, quarter.getVolume());
        ns.increaseVolume(0);
        assertEquals(55, whole.getVolume());
        assertEquals(50, dottedHalf.getVolume());
        ns.increaseVolume(1);
        assertEquals(55, dottedHalf.getVolume());
        assertEquals(50, nx.getVolume());
        ns.increaseVolume(2);
        assertEquals(55, nx.getVolume());
    }

    @Test
    public void TestIncreaseVolumeMultipleMeasuresMultipleTimes() {
        ns.addNote(whole);
        ns.addNote(dottedHalf);
        ns.addNote(quarter);
        Note nx = new Note(5, WHOLE);
        ns.addNote(nx);

        assertEquals(50, quarter.getVolume());
        ns.increaseVolume(0);
        assertEquals(55, whole.getVolume());
        assertEquals(50, dottedHalf.getVolume());
        ns.increaseVolume(1);
        assertEquals(50, nx.getVolume());
        ns.increaseVolume(2);
        ns.increaseVolume(0);
        ns.increaseVolume(0);
        ns.increaseVolume(0);
        ns.increaseVolume(0);
        ns.increaseVolume(2);
        ns.increaseVolume(2);
        assertEquals(75, whole.getVolume());
        assertEquals(65, nx.getVolume());
        assertEquals(55, dottedHalf.getVolume());
    }

    @Test
    public void TestDecreaseVolumeOneMeasureOnce() {
        ns.addNote(quarter);
        ns.addNote(sixteenth);
        assertEquals(50, sixteenth.getVolume());
        assertEquals(50, quarter.getVolume());
        ns.decreaseVolume(0);
        assertEquals(45, sixteenth.getVolume());
        assertEquals(45, quarter.getVolume());
    }

    @Test
    public void TestDecreaseVolumeMultipleMeasuresOnce() {
        ns.addNote(whole);
        ns.addNote(dottedHalf);
        ns.addNote(quarter);
        Note nx = new Note(5, WHOLE);
        ns.addNote(nx);

        assertEquals(50, quarter.getVolume());
        ns.decreaseVolume(0);
        assertEquals(45, whole.getVolume());
        assertEquals(50, dottedHalf.getVolume());
        ns.decreaseVolume(1);
        assertEquals(45, dottedHalf.getVolume());
        assertEquals(50, nx.getVolume());
        ns.decreaseVolume(2);
        assertEquals(45, nx.getVolume());
    }

    @Test
    public void TestDecreaseVolumeMultipleMeasuresMultipleTimes() {
        ns.addNote(whole);
        ns.addNote(dottedHalf);
        ns.addNote(quarter);
        Note nx = new Note(5, WHOLE);
        ns.addNote(nx);

        assertEquals(50, quarter.getVolume());
        ns.decreaseVolume(0);
        assertEquals(45, whole.getVolume());
        assertEquals(50, dottedHalf.getVolume());
        ns.decreaseVolume(1);
        assertEquals(50, nx.getVolume());
        ns.decreaseVolume(2);
        ns.decreaseVolume(0);
        ns.decreaseVolume(0);
        ns.decreaseVolume(0);
        ns.decreaseVolume(0);
        ns.decreaseVolume(2);
        ns.decreaseVolume(2);
        assertEquals(25, whole.getVolume());
        assertEquals(35, nx.getVolume());
        assertEquals(45, dottedHalf.getVolume());
    }
}
