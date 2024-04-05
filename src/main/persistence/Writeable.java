package persistence;

import org.json.JSONObject;

/**
 * Represents a class that can be written as a JSONObject
 * CREDIT: CPSC 210 JsonSerializationDemo Project
 */
public interface Writeable {
    // EFFECTS: returns the current object as a JSON object
    JSONObject toJson();
}
