package ui;

import model.Note;
import model.Note.NoteLength;
import model.NoteSheet;

import java.util.Scanner;

public class Interface {
    private Scanner scanner;
    private NoteSheet noteSheet;

    public Interface() {
        this.scanner = new Scanner(System.in);
        this.noteSheet = new NoteSheet(getTimeSig());
        showOptions();
        getResponse(scanner.next().toLowerCase().charAt(0));
    }

    private void getResponse(char response) {
        while (response != 'e') {
            switch (response) {
                case 'a':
                    addNote();
                    break;
                case 'r':
                    remove();
                    break;
                case 'u':
                    increaseVolume();
                    break;
                case 'd':
                    decreaseVolume();
                    break;
                case 's':
                    render();
                    break;
                default:
                    throw new IllegalArgumentException("Please enter a character from the list above.");
            }
            showOptions();
            response = scanner.next().toLowerCase().charAt(0);
        }
    }

    private void remove() {
        this.noteSheet.removeNote();
        System.out.println("Note Removed!\n\n");
    }

    private void render() {
        StaffRenderer sr = new StaffRenderer(this.noteSheet);
        sr.render();
    }

    private void addNote() {
        System.out.println("Enter the length of the note you want to add:\n\t-1 = Whole\n\t-2 = Dotted Half");
        System.out.println("\t-3 = Half\n\t-4 = Dotted Quarter\n\t-5 = Quarter\n\t-6 = Dotted Eighth\n\t-7 = Eighth");
        System.out.print("\t-8 = Sixteenth\nLength: ");
        int length = scanner.nextInt();
        System.out.print("Enter the pitch of the note you want to add:\n\t(note value from 1-20, 1 = middle C,");
        System.out.print("20 = high G.\nPitch: ");
        int pitch = scanner.nextInt();
        noteSheet.addNote(new Note(pitch, NoteLength.valueOf(length)));
        System.out.println("Note Added!\n\n");
    }

    private void decreaseVolume() {
        System.out.println("Volume Decreased!");
    }

    private void increaseVolume() {
        System.out.println("Volume Increased!");
    }

    private int getTimeSig() throws IllegalArgumentException {
        System.out.println("Welcome to the Music Note Interface. \n Please select your time signature:");
        System.out.print("Time signature xx / 4: ");
        int timeSig = scanner.nextInt();
        if (timeSig > 10 | timeSig < 1) {
            throw new IllegalArgumentException("Please enter a number between 1 and 10");
        }
        return timeSig;
    }

    private void showOptions() {
        System.out.println("Choose your option:\n\t-Add a note(a)\n\t-Remove last Note(r)");
        System.out.println("\t-Increase Volume of a measure(u)\n\t-Decrease Volume of a measure(d)");
        System.out.println("\t-Render the staff (s)\n\t-Exit (e)");
    }
}
