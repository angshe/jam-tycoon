package model;

import org.json.JSONArray;
import org.json.JSONObject;

import exceptions.NoMoney;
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

    // EFFECTS: takes in the name of a fruit and returns the amount of the named fruit owned
    public int fruitAmount(String name) {
        return -1;//stub
    }

    // EFFECTS: returns the amount of crops that are planted and need to be watered
    public int getCropsNeedWatering() {
        return -1;//stub
    }

    // EFFECTS: returns the number of crops that are planted and can be harvested
    public int getCropsHarvestable() {
        return -1;//stub
    }

    // MODIFIES: this
    // EFFECTS: water growing crops
    public void water() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: harvest all plants that can be harvested
    public void harvestCrops() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: adds money from selling jam and adds jam to sold and removes from inventory
    public void sell(Jam soldJam) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: checks if user has enough funds and subtracts the money spent from buying seeds
    //          and then adds the purchased seeds to crops
    public void spendMoney(int input) throws NoMoney {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: if a jam has the promotional fruit updates its price by the promo rate
    public void updateJamPrices() {

    }

    // EFFECTS: generates the daily promotional fruit
    public String generateDailyPromo() {
        return "";//stub
    }

    // MODIFIES: this
    // EFFECTS: checks if the quota has been met at the end of the week
    //          otherwise throws NoMoney exception
    public void metQuota() throws NoMoney {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: moves the date +1, if it reaches the end of the week reset
    public void updateDate() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: resets water status and grows all watered crops
    public void updateCrops() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: resets and sets the daily promotional fruit and rates
    public void setDailyPromo() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: checks if user has enough money to pay their bills and pays it
    public void payBills() throws NoMoney {
        //stub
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
