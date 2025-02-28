package model;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// a class which handles all of JamGameApp's background computations
public class JamGame implements Writable {
    private GameState gameState;
    private Inventory inv;

    // EFFECTS: constructor for JamGame
    public JamGame(GameState gameState, Inventory inv) {
        this.gameState = gameState;
        this.inv = inv;
    }

    // EFFECTS: returns the gameState
    public GameState getGameState() {
        return gameState;
    }


    // MODIFIES: this
    // EFFECTS: sets the gameState
    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }


    // EFFECTS: returns the inventory
    public Inventory getInv() {
        return inv;
    }


    // MODIFIES: this
    // EFFECTS: sets the gameState
    public void setInv(Inventory inv) {
        this.inv = inv;
    }

    // EFFECTS: implementing writable method
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("game state", gameState.toJson());
        json.put("inv", inv.toJson());
        return json;
    }

}
