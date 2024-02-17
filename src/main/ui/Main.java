package ui;

import model.*;

public class Main {
    public static void main(String[] args) {
        NoteSheet n = new NoteSheet(5);
        n.addNote(new Note(6, Note.NoteLength.EIGHTH));
        n.addNote(new Note(7, Note.NoteLength.DOTTED_EIGHTH));
        n.addNote(new Note(8, Note.NoteLength.SIXTEENTH));
        n.addNote(new Note(8, Note.NoteLength.DOTTED_QUARTER));
        n.addNote(new Note(19, Note.NoteLength.WHOLE));
        n.addNote(new Note(14, Note.NoteLength.DOTTED_HALF));
        n.addNote(new Note(2, Note.NoteLength.QUARTER));
        StaffRenderer renderer = new StaffRenderer(n);
        renderer.render();
    }
}
