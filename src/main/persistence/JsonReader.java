package persistence;

import java.io.IOException;

import org.json.JSONObject;

import ui.JamGame;
import model.Fruit;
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

    // EFFECTS: parses jamgame from JSON object and returns jamgame on file
    private JamGame parseJamGame(JSONObject jsonObject) {
        return null; //stub
    }

}
