package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.json.JSONObject;

import model.JamGame;
import model.Fruit;
import model.GameState;
import model.Inventory;
import model.Jam;

// a reader that reads JamGame from JSON data stored in file
// code is based on the example provided by the 210 Github: 
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class JsonReader {
    private String source;

    // EFFECTS: constructs a reader which will read the given source file
    public JsonReader(String source) {
        //stub
    }

    // EFFECTS: reads jamgame from file and returns it, throwing an
    //          IOException if an error occurs while reading data from file
    public JamGame read() throws IOException {
        return null; //stub
    }

    // EFFECTS: reads source file and returns it as a string
    private String readFile(String source) throws IOException {
        return null; //stub
    }

    // EFFECTS: parses JamGame from JSON object and returns it
    private JamGame parseJamGame(JSONObject jsonObject) {
        return null; //stub
    }

    // MODIFIES: jg
    // EFFECTS: parses gamestate from JSON object and adds them to workroom
    private void addGameState(JamGame jg, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: jg
    // EFFECTS: parses inventory from JSON object and adds them to workroom
    private void addInventory(JamGame jg, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: jg
    // EFFECTS: parses a jamList from JSON object and adds them to workroom
    private void addJamList(JamGame jg, JSONObject jsonObject, String name) {
        //stub
    }

    // MODIFIES: jg
    // EFFECTS: parses a fruitlist from JSON object and adds them to workroom
    private void addFruitList(JamGame jg, JSONObject jsonObject, String name) {
        //stub
    }

    // MODIFIES: jg
    // EFFECTS:  parses jam from JSON object and adds them to workroom
    private void addJam(JamGame jg, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: jg
    // EFFECTS: parses fruit from JSON object and adds them to workroom
    private void addFruit(JamGame jg, JSONObject jsonObject) {
        //stub
    }


}
