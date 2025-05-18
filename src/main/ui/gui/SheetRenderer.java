package ui.gui;


import model.Measure;
import model.Note;
import model.NoteLength;
import model.NoteSheet;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Renders graphics for all elements in the noteSheet it contains.
 */
public class SheetRenderer extends JPanel {

    private static final int MUSIC_LINES_SPACE = 25;
    private static final int NOTE_SPACE = 50;
    private static final int ACCIDENTAL_SPACE = 20;
    private static final int MIN_WIDTH = 1000;
    private static final int HEIGHT = 350;

    private NoteSheet noteSheet;
    private NoteLength selectedDuration = NoteLength.QUARTER;

    public SheetRenderer(int timeSig) {
        super();
        this.noteSheet = new NoteSheet(timeSig);
        setPreferredSize(new Dimension(MIN_WIDTH, HEIGHT));
        setMinimumSize(new Dimension(MIN_WIDTH, HEIGHT));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int y = e.getY();
                int pitch = getPitchFromY(y);
                if (pitch >= 1 && pitch <= 20) {
                    Note note = new Note(pitch, selectedDuration);
                    addNote(note);
                    repaint();
                }
            }
        });
    }

    public NoteSheet getNoteSheet() {
        return noteSheet;
    }

    // EFFECTS: paints grid, playback line, and all figures in drawing
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawHorizontalNotesLines(g);
        displayTimeSigAndClef(g);
        drawNotes(g);
    }

    // MODIFIES: g
    // EFFECTS: draws notes on the gui given note's position on the staff
    //          accidentals if needed
    private void drawNotes(Graphics g) {
        int pos = 100;
        for (Measure measure : this.noteSheet.getStaff()) {
            for (Note note : measure.getNotes()) {
                if (drawAccidental(g, pos, note)) {
                    pos += ACCIDENTAL_SPACE;
                }
                drawNoteHead(g, pos, note);
                if (note.getPitch() == 1 | note.getPitch() == 2) {
                    addLowerLine(g, pos);
                }
                pos += NOTE_SPACE;
            }
            drawMeasureLine(g, pos);
            pos += ACCIDENTAL_SPACE;
        }
    }

    // MODIFIES: g
    // EFFECTS: draws accidentals on the gui given the given note's position
    private boolean drawAccidental(Graphics g, int pos, Note note) {
        if (isSharp(note)) {
            BufferedImage img;
            try {
                img = ImageIO.read(new File("data/images/sharp_sign.png"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            g.drawImage(img, pos, getPitchYPos(note.getPitch()) + 57,
                    ACCIDENTAL_SPACE, 40, (img1, infoflags, x, y, width, height) -> false);
            return true;
        }
        return false;
    }

    // EFFECTS: returns true if the given note is sharp
    private boolean isSharp(Note note) {
        int p = note.getPitch();
        return p == 2 | p == 4 | p == 7 | p == 9 | p == 11 | p == 14 | p == 16 | p == 19;
    }

    // MODIFIES: g
    // EFFECTS: draws note head image on the staff given the x position and the given note's
    //          duration and pitch.
    private void drawNoteHead(Graphics g, int xpos, Note note) {
        BufferedImage img;
        try {
            img = ImageIO.read(new File(getImagePathName(note)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        g.drawImage(img, xpos, getPitchYPos(note.getPitch()), 35, 85, (img1, infoflags, x, y, width, height) -> false);
    }

    // EFFECTS: returns the y-axis position of a note image given its pitch
    private int getPitchYPos(int pitch) {
        if (pitch == 1 | pitch == 2) {
            return 100;
        } else if (pitch == 3 | pitch == 4) {
            return 86;
        } else if (pitch == 5) {
            return 75;
        } else if (pitch == 6 | pitch == 7) {
            return 65;
        } else if (pitch == 8 | pitch == 9) {
            return 50;
        } else if (pitch == 10 | pitch == 11) {
            return 38;
        } else if (pitch == 12) {
            return 25;
        } else if (pitch == 13 | pitch == 14) {
            return 13;
        } else if (pitch == 15 | pitch == 16) {
            return 0;
        } else {
            return getPitchYPosHigh(pitch);
        }
    }

    // EFFECTS: returns the y-axis position of a note image given its pitch (higher pitched)
    private int getPitchYPosHigh(int pitch) {
        if (pitch == 18 | pitch == 19) {
            return -23;
        } else if (pitch == 17) {
            return -10;
        } else {
            return -35;
        }
    }

    // MODIFIES: g
    // EFFECTS: draws a lower note line for a middle C at the given x-axis
    private void addLowerLine(Graphics g, int xpos) {
        Color save = g.getColor();
        g.setColor(new Color(0, 0, 0, 255));
        g.drawLine(xpos - 8, 173, xpos + 30, 173);
        g.setColor(save);
    }

    private String getImagePathName(Note note) {
        switch (note.getLength()) {
            case WHOLE:
                return "data/images/whole_note.png";
            case DOTTED_HALF:
                return "data/images/dotted_half_note.png";
            case HALF:
                return "data/images/half_note.png";
            case DOTTED_QUARTER:
                return "data/images/dotted_quarter_note.png";
            case QUARTER:
                return "data/images/quarter_note.png";
            case DOTTED_EIGHTH:
                return "data/images/dotted_eighth_note.png";
            case EIGHTH:
                return "data/images/eighth_note.png";
            default:
                return "data/images/sixteenth_note.png";
        }
    }

    // MODIFIES: g
    // EFFECTS: draws a measure line through the staff at the given x-axis.
    private void drawMeasureLine(Graphics g, int xpos) {
        Color save = g.getColor();
        g.setColor(new Color(0, 0, 0, 255));
        g.drawLine(xpos + 10, 50, xpos + 10, 50 + (MUSIC_LINES_SPACE * 4));
        g.setColor(save);
    }

    // MODIFIES: g
    // EFFECTS: draws the time signature and clef on the staff
    private void displayTimeSigAndClef(Graphics g) {
        g.setFont(new Font("Times New Roman", Font.PLAIN, 60));
        g.drawString(Integer.toString(noteSheet.getTimeSignature()), 55, 100);
        g.drawString("4", 55, 150);
        BufferedImage img;
        try {
            img = ImageIO.read(new File("data/images/treble_clef.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        g.drawImage(img, 10, 50, 40, 100, (img1, infoflags, x, y, width, height) -> false);
    }

    // MODIFIES: g
    // EFFECTS: draws 5 staff lines with lines MUSIC_LINES_SPACE apart.
    private void drawHorizontalNotesLines(Graphics g) {
        Color save = g.getColor();
        g.setColor(new Color(0, 0, 0, 255));
        for (int y = 50; y < 175; y += MUSIC_LINES_SPACE) {
            g.drawLine(0, y, getWidth(), y);
        }
        g.setColor(save);
    }

    // MODIFIES: this
    // EFFECTS: adds the given note to the noteSheet and updates the panel size if needed
    public void addNote(Note note) {
        noteSheet.addNote(note);
        updatePanelSize();
    }

    // MODIFIES: this
    // EFFECTS: removes the last note from the staff and updates the panel size if needed
    public void removeNote() {
        noteSheet.removeNote();
        updatePanelSize();
        repaint();
    }

    // MODIFIES: this
    // EFFECTS: sets noteSheet to the given note sheet.
    public void setNoteSheet(NoteSheet ns) {
        this.noteSheet = ns;
    }

    // MODIFIES: this
    // EFFECTS: sets the duration for the next note to be added
    public void setSelectedDuration(NoteLength duration) {
        this.selectedDuration = duration;
    }

    // EFFECTS: returns the currently selected note duration
    public NoteLength getSelectedDuration() {
        return selectedDuration;
    }

    // MODIFIES: this
    // EFFECTS: updates the panel size based on the number of notes
    private void updatePanelSize() {
        int totalWidth = calculateTotalWidth();
        if (totalWidth > getPreferredSize().width) {
            setPreferredSize(new Dimension(totalWidth, HEIGHT));
            revalidate();
        }
    }

    // EFFECTS: calculates the total width needed for all notes
    private int calculateTotalWidth() {
        int width = 100; // Initial space for clef and time signature
        for (Measure measure : noteSheet.getStaff()) {
            for (Note note : measure.getNotes()) {
                width += NOTE_SPACE;
                if (isSharp(note)) {
                    width += ACCIDENTAL_SPACE;
                }
            }
            width += ACCIDENTAL_SPACE; // Space for measure line
        }
        return Math.max(width, MIN_WIDTH);
    }

    // MODIFIES: this
    // EFFECTS: maps a y-coordinate to a pitch value (1-20)
    private int getPitchFromY(int y) {
        if (y < 50) {
            return 20;
        }
        if (y > 175) {
            return 1;
        }
        int relativeY = y - 50;
        int line = relativeY / MUSIC_LINES_SPACE;
        int remainder = relativeY % MUSIC_LINES_SPACE;
        int pitch = 16 - (line * 2);
        if (remainder > MUSIC_LINES_SPACE / 2) {
            pitch--;
        }
        return Math.max(1, Math.min(20, pitch));
    }
}
