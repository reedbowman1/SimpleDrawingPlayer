package persistence;

import model.Measure;
import model.Note;
import model.NoteSheet;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static model.NoteLength.*;
import static org.junit.jupiter.api.Assertions.*;

// CREDIT: CPSC 210 JsonSerializationDemo Project
class JsonReaderTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyNoteSheet() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyNoteSheet.json");
        try {
            NoteSheet ns = reader.read();
            assertEquals(7, ns.getTimeSignature());
            assertEquals(0, ns.getStaff().get(0).getNotes().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralNoteSheet() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralNoteSheet.json");
        try {
            NoteSheet ns = reader.read();
            assertEquals(4, ns.getTimeSignature());
            List<Measure> measures = ns.getStaff();
            assertEquals(2, measures.size());
            List<Note> m1 = measures.get(0).getNotes();
            List<Note> m2 = measures.get(1).getNotes();
            assertEquals(3, m1.size());
            assertEquals(2, m2.size());

            assertEquals(13, m1.get(0).getPitch());
            assertEquals(8, m1.get(1).getPitch());
            assertEquals(10, m1.get(2).getPitch());
            assertEquals(10, m2.get(0).getPitch());
            assertEquals(4, m2.get(1).getPitch());

            assertEquals(HALF, m1.get(0).getLength());
            assertEquals(DOTTED_QUARTER, m1.get(1).getLength());
            assertEquals(EIGHTH, m1.get(2).getLength());
            assertEquals(EIGHTH, m2.get(0).getLength());
            assertEquals(QUARTER, m2.get(1).getLength());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}