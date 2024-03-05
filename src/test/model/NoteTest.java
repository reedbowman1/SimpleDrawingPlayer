package model;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NoteTest {
    @Test
    public void TestToJsonMiddlePitch() {
        Note n = new Note(15, NoteLength.DOTTED_HALF);
        JSONObject expected = new JSONObject();
        expected.put("pitch", 15);
        expected.put("length", 2);
        assertEquals(expected.get("pitch"), n.toJson().get("pitch"));
        assertEquals(expected.get("length"), n.toJson().get("length"));
    }

    @Test
    public void TestToJsonLowPitch() {
        Note n = new Note(1, NoteLength.DOTTED_HALF);
        JSONObject expected = new JSONObject();
        expected.put("pitch", 1);
        expected.put("length", 2);
        assertEquals(expected.get("pitch"), n.toJson().get("pitch"));
        assertEquals(expected.get("length"), n.toJson().get("length"));
    }

    @Test
    public void TestToJsonHighPitch() {
        Note n = new Note(20, NoteLength.DOTTED_HALF);
        JSONObject expected = new JSONObject();
        expected.put("pitch", 20);
        expected.put("length", 2);
        assertEquals(expected.get("pitch"), n.toJson().get("pitch"));
        assertEquals(expected.get("length"), n.toJson().get("length"));
    }
}
