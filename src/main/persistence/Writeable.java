package persistence;

import org.json.JSONObject;

public interface Writeable {
    // EFFECTS: returns object as a JSON object
    // CREDIT: CPSC 210 JsonSerializationDemo Project
    JSONObject toJson();
}
