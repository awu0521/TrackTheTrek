package persistence;

import org.json.JSONObject;


// This class is modeled after a sample given in CPSC 210 at ubc 2025S2.
// Source: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

public interface Writable {

    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
