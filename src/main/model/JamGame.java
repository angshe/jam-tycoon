package model;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// a class which handles all of JamGameApp's background computations
public class JamGame implements Writable {
    private GameState gameState;
    private Inventory inv;

    // EFFECTS: constructor for JamGame
    public JamGame() {
        //stub
    }

    // EFFECTS: implementing writable method
    @Override
    public JSONObject toJson() {
        return null; //stub

    }

}
