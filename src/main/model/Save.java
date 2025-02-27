package model;

import persistence.Writable;

// a class that helps JSON set all of the values of the variables when loading a file
public class Save implements Writable {
    private int saveNumber;
    private GameState gameState;
    private Inventory inv;

    // EFFECTS: constructs a LoadGame with blank values for all objects
    public Save(int saveNumber) {
        //stub
    }

    // EFFECTS: returns the save number of this save
    public int getSaveNumber() {
        return 0; //stub
    }

    // MODIFIES: this
    // EFFECTS: loads the values of gameState to this save's gameState
    public void setGameState(GameState gameState) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: loads the inventory from file to this save's inventory
    public void setInventory(Inventory inv) {
        //stub
    }

    // EFFECTS: transforms data from this save as a JSON object
    @Override
    public JSONObject toJson() {
        return null; //stub
    }

    // EFFECTS: returns data from this save as a JSON array
    private JSONArray dataToJson() {
        return null; //stub
    }
}
