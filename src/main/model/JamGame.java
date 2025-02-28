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

    // EFFECTS: returns the gameState
    public GameState getGameState() {
        return null; //stub
    }


    // MODIFIES: this
    // EFFECTS: sets the gameState
    public void setGameState(GameState gameState) {
        //stub
    }


    // EFFECTS: returns the inventory
    public Inventory getInv() {
        return null; //stub
    }


    // MODIFIES: this
    // EFFECTS: sets the gameState
    public void setInv(Inventory inv) {
        //stub
    }

    // EFFECTS: implementing writable method
    @Override
    public JSONObject toJson() {
        return null; //stub

    }

}
