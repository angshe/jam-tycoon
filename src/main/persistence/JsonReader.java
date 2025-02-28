package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import org.json.JSONObject;

import ui.JamGame;
import model.Fruit;
import model.Jam;
import model.Save;

// a reader that reads JamGame from JSON data stored in file
// code is based on the example provided by the 210 Github: 
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class JsonReader {
    private String source;

    // EFFECTS: constructs a reader which will read the given source file
    public JsonReader(String source) {
        this.source = source;
    }


    // EFFECTS: reads jamgame from file and returns it, throwing an
    //          IOException if an error occurs while reading data from file
    public JamGame read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseJamGame(jsonObject);
    }

    // EFFECTS: reads source file and returns it as a string
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses save from JSON object and returns it
    private JamGame parseSave(JSONObject jsonObject) {
        return null; //stub
    }

    // MODIFIES: save
    // EFFECTS: parses data from JSON object and adds them to save
    private void loadSave(Save save, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: save
    // EFFECTS: parses GameState info from JSON object and adds to save
    private void addGameState() {
        //stub
    }

    // MODIFIES: save
    // EFFECTS: parses Inventory info from JSON object and adds to save
    private void addInventory() {
        
    }

}
