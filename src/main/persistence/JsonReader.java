package persistence;

import model.HikesDone;
import model.Wishlist;
import model.CompletedHike;
import model.ToDoHike;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// This class is modeled after a sample given in CPSC 210 at ubc 2025S2.
// Source: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents reader that reads saved json file and returns a Wishlist or HikesDone 
public class JsonReader {
    private String source;

    // constructor:
    public JsonReader(String source) {
        this.source = source;
    } 

    // EFFECTS: reads Wishlist from file and returns it;
    //          throws IOException if an error occurs reading data form file
    public Wishlist readW() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseWishlist(jsonObject);
    }

    // EFFECTS: reads HikesDone from file and returns it;
    //          throws IOException if an error occurs reading data form file
    public HikesDone readD() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseHikesDone(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses Wishlist from JSON object and returns it
    private Wishlist parseWishlist(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Wishlist w = new Wishlist(name);
        addToDoHikes(w, jsonObject);
        return w;
    }

    // EFFECTS: parses HikesDone from JSON object and returns it
    private HikesDone parseHikesDone(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        HikesDone d = new HikesDone(name);
        addCompletedHikes(d, jsonObject);
        return d;
    }

    // MODIFIES: Wishlist
    // EFFECTS: parses list of ToDoHike from json file and adds to the Wishlist
    private void addToDoHikes(Wishlist w, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("Wishlist");
        for (Object json : jsonArray) {
            JSONObject nextToDoHike = (JSONObject) json;
            addToDoHike(w, nextToDoHike);
        }
    }

    // MODIFIES: Wishlist
    // EFFECTS: parses ToDoHike from JSON Object and adds it to Wishlist
    private void addToDoHike(Wishlist w, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String location = jsonObject.getString("location");
        Double length = jsonObject.getDouble("length");
        String date = jsonObject.getString("date");
        ToDoHike h = new ToDoHike(name, location, length, date);
        w.addHike(h);
    }

    // MODIFIES: HikesDone
    // EFFECTS: parses list of CompletedHike from json file and adds to the HikesDone
    private void addCompletedHikes(HikesDone h, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("HikesDone");
        for (Object json : jsonArray) {
            JSONObject nextCompletedHike = (JSONObject) json;
            addCompletedHike(h, nextCompletedHike);
        }
    }

    // MODIFIES: HikesDone
    // EFFECTS: parses CompletedHike from JSON Object and adds it to HikesDone
    private void addCompletedHike(HikesDone h, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Double time = jsonObject.getDouble("time");
        Double length = jsonObject.getDouble("length");
        String date = jsonObject.getString("date");
        Integer rating = jsonObject.getInt("rating");
        CompletedHike c = new CompletedHike(name, time, length, date, rating);
        h.addHike(c);
    }








}
