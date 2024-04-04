package ui.console;

import model.Note;
import model.NoteLength;
import model.NoteSheet;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


/**
 * Provides user interface for the console
 */
public class Interface {
    private static final String JSON_STORE = "./data/notesheet.json";
    private Scanner scanner;
    private NoteSheet noteSheet;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    public Interface() {
        this.scanner = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        if (chooseLoad()) {
            this.noteSheet = new NoteSheet(getTimeSig());
        }
        showOptions();
        parseResponse(scanner.next().toLowerCase().charAt(0));
    }

    private boolean chooseLoad() {
        System.out.println("\nSelect from:\n\t-Load from file (l)\n\t-Create new file (n)");
        String response = scanner.next();
        if (response.equals("l")) {
            try {
                noteSheet = jsonReader.read();
                System.out.print("Loaded staff with time signature " + noteSheet.getTimeSignature());
                System.out.println("/4 from " + JSON_STORE);
                return false;
            } catch (IOException e) {
                System.out.println("Unable to read from file: " + JSON_STORE);
                return true;
            }
        } else if (!response.equals("n")) {
            throw new IllegalArgumentException("Please enter a character from the list above.");
        }
        return true;
    }

    private void parseResponse(char response) {
        while (response != 'e') {
            switch (response) {
                case 'a':
                    addNote();
                    break;
                case 'r':
                    remove();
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
        quitAndSave();
    }

    private void quitAndSave() {
        System.out.println("\nSelect from:\n\t-Save file (s)\n\t-Exit without saving (q)");
        String response = scanner.next();
        if (response.equals("s")) {
            try {
                jsonWriter.open();
                jsonWriter.write(noteSheet);
                jsonWriter.close();
                System.out.print("Saved staff with time signature " + noteSheet.getTimeSignature());
                System.out.println("/4 to " + JSON_STORE);
            } catch (FileNotFoundException e) {
                System.out.println("Unable to write to file: " + JSON_STORE);
            }
        } else if (!response.equals("q")) {
            throw new IllegalArgumentException("Please enter a character from the list above.");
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
        System.out.println("\t-Render the staff (s)\n\t-Exit (e)");
    }

    public static void main(String[] args) {
        new Interface();
    }
}
