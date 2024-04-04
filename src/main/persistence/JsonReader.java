package persistence;

import model.Note;
import model.NoteLength;
import model.NoteSheet;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

/**
 * Represents a reader that reads workroom from JSON data stored in file
 * CREDIT: CPSC 210 JsonSerializationDemo Project
 */
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads NoteSheet from file and returns it;
    // throws IOException if an error occurs reading data from file
    public NoteSheet read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseNoteSheet(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses note sheet from JSON object and returns it
    private NoteSheet parseNoteSheet(JSONObject jsonObject) {
        int timeSig = jsonObject.getInt("timeSignature");
        NoteSheet ns = new NoteSheet(timeSig);
        addNotes(ns, jsonObject);
        return ns;
    }

    // MODIFIES: ns
    // EFFECTS: parses notes from JSON object and adds them to the note sheet
    private void addNotes(NoteSheet ns, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("notes");
        for (Object json : jsonArray) {
            JSONObject nextNote = (JSONObject) json;
            addNote(ns, nextNote);
        }
    }

    // MODIFIES: ns
    // EFFECTS: parses note from JSON object and adds it to the note sheet
    private void addNote(NoteSheet ns, JSONObject jsonObject) {
        int pitch = jsonObject.getInt("pitch");
        NoteLength length = NoteLength.valueOf(jsonObject.getInt("length"));
        Note nextNote = new Note(pitch, length);
        ns.addNote(nextNote);
    }
}
