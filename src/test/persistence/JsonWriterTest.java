package persistence;

import model.Measure;
import model.Note;

import model.NoteSheet;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static model.NoteLength.*;
import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyNoteSheet() {
        try {
            NoteSheet ns = new NoteSheet(5);
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyNoteSheet.json");
            writer.open();
            writer.write(ns);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyNoteSheet.json");
            ns = reader.read();
            assertEquals(5, ns.getTimeSignature());
            assertEquals(0, ns.getStaff().get(0).getNotes().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralNoteSheet() {
        try {
            NoteSheet ns = new NoteSheet(4);
            ns.addNote(new Note(13, HALF));
            ns.addNote(new Note(8, DOTTED_QUARTER));
            ns.addNote(new Note(10, QUARTER));
            ns.addNote(new Note(4, QUARTER));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralNoteSheet.json");
            writer.open();
            writer.write(ns);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralNoteSheet.json");
            ns = reader.read();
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
            fail("Exception should not have been thrown");
        }
    }
}