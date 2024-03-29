package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static model.NoteLength.*;
import static org.junit.jupiter.api.Assertions.*;

public class MeasureTest {
    private Measure m;
    private Note whole;
    private Note dottedHalf;
    private Note quarter;
    private Note sixteenth;
    private Note dottedQuarter;

    @BeforeEach
    public void setup() {
        m = new Measure(4);
        whole = new Note(5, WHOLE);
        dottedHalf = new Note(5, DOTTED_HALF);
        quarter = new Note(5, QUARTER);
        sixteenth = new Note(5, SIXTEENTH);
        dottedQuarter = new Note(5, DOTTED_QUARTER);
    }

    @Test
    public void TestConstructor() {
        assertTrue(m.getNotes().isEmpty());
        assertEquals(0, m.getFilledBeats());
    }

    @Test
    public void TestAddNoteOneNote() {
        assertNull(m.addNote(dottedHalf));
        assertEquals(12, m.getFilledBeats());
        assertEquals(1, m.getNumNotes());
    }

    @Test
    public void TestAddNoteTwoNotes() {
        assertNull(m.addNote(quarter));
        assertNull(m.addNote(dottedHalf));
        assertEquals(16, m.getFilledBeats());
        assertEquals(2, m.getNumNotes());
    }

    @Test
    public void TestAddNoteTwoNotesOverflow() {
        assertNull(m.addNote(dottedHalf));
        List<Note> n = m.addNote(dottedQuarter);
        assertEquals(16, m.getFilledBeats());
        assertEquals(2, m.getNumNotes());
        assertEquals(1, n.size());
        assertEquals(EIGHTH, n.get(0).getLength());
    }

    @Test
    public void TestAddNoteNotesOverflow() {
        assertNull(m.addNote(sixteenth));
        assertNull(m.addNote(sixteenth));
        List<Note> n = m.addNote(whole);
        assertEquals(16, m.getFilledBeats());
        assertEquals(4, m.getNumNotes());
        assertEquals(1, n.size());
        assertEquals(EIGHTH, n.get(0).getLength());
    }

    @Test
    public void TestAddNoteNotesOverflowTwiceNewMeasure() {
        assertNull(m.addNote(dottedHalf));
        assertNull(m.addNote(new Note(6, DOTTED_EIGHTH)));
        List<Note> n = m.addNote(new Note(5, HALF));
        assertEquals(16, m.getFilledBeats());
        assertEquals(3, m.getNumNotes());
        assertEquals(2, n.size());
        assertEquals(DOTTED_QUARTER, n.get(0).getLength());
    }

    @Test
    public void TestAddNoteFilledMeasure() {
        assertNull(m.addNote(dottedHalf));
        assertNull(m.addNote(quarter));
        List<Note> n = m.addNote(new Note(6, HALF));
        assertEquals(16, m.getFilledBeats());
        assertEquals(2, m.getNumNotes());
        assertEquals(1, n.size());
        assertEquals(HALF, n.get(0).getLength());
    }

    @Test
    public void TestAddNoteOverflowToDottedQuarter() {
        assertNull(m.addNote(dottedHalf));
        assertNull(m.addNote(quarter));
        List<Note> n = m.addNote(new Note(9, DOTTED_QUARTER));
        assertEquals(16, m.getFilledBeats());
        assertEquals(2, m.getNumNotes());
        assertEquals(1, n.size());
        assertEquals(DOTTED_QUARTER, n.get(0).getLength());
    }

    @Test
    public void TestAddNoteOverflowToHalf() {
        assertNull(m.addNote(new Note(16, HALF)));
        assertNull(m.addNote(quarter));
        List<Note> n = m.addNote(new Note(18, DOTTED_HALF));
        assertEquals(16, m.getFilledBeats());
        assertEquals(3, m.getNumNotes());
        assertEquals(1, n.size());
        assertEquals(HALF, n.get(0).getLength());
    }

    @Test
    public void TestRemoveOneNote() {
        m.addNote(sixteenth);
        assertEquals(1, m.getNumNotes());
        assertEquals(sixteenth, m.removeNote());
        assertEquals(0, m.getNumNotes());
    }

    @Test
    public void TestRemoveMultipleNotes() {
        m.addNote(sixteenth);
        m.addNote(quarter);
        assertEquals(2, m.getNumNotes());
        assertEquals(quarter, m.removeNote());
        assertEquals(1, m.getNumNotes());
        assertEquals(1, m.getFilledBeats());
    }

    @Test
    public void TestRemoveOverflowNotes() {
        m.addNote(sixteenth);
        m.addNote(whole);
        assertEquals(3, m.getNumNotes());
        Note n = m.removeNote();
        assertEquals(2, m.getNumNotes());
        assertEquals(DOTTED_EIGHTH, n.getLength());
        assertEquals(13, m.getFilledBeats());
        n = m.removeNote();
        assertEquals(1, m.getNumNotes());
        assertEquals(DOTTED_HALF, n.getLength());
        assertEquals(1, m.getFilledBeats());
        m.removeNote();
        assertEquals(0, m.getNumNotes());
        assertEquals(0, m.getFilledBeats());
    }

    @Test
    public void TestRemoveTooManyNotes() {
        m.addNote(sixteenth);
        m.addNote(whole);
        assertEquals(3, m.getNumNotes());
        Note n = m.removeNote();
        assertEquals(2, m.getNumNotes());
        assertEquals(DOTTED_EIGHTH, n.getLength());
        assertEquals(13, m.getFilledBeats());
        n = m.removeNote();
        assertEquals(1, m.getNumNotes());
        assertEquals(DOTTED_HALF, n.getLength());
        assertEquals(1, m.getFilledBeats());
        m.removeNote();
        assertEquals(0, m.getNumNotes());
        assertEquals(0, m.getFilledBeats());
        m.removeNote();
        m.removeNote();
        assertEquals(0, m.getNumNotes());
        assertEquals(0, m.getFilledBeats());
    }
}
