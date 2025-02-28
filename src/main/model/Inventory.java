package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// a class which preserves all of the items in a user's inventory
public class Inventory implements Writable {
    private ArrayList<Jam> jamInventory;
    private ArrayList<Fruit> fruitInventory;
    private ArrayList<Fruit> crops;
    private ArrayList<Jam> recipes;
    private double money;

    // EFFECTS: inventory constructor
    public Inventory() {
        jamInventory = new ArrayList<>();

        fruitInventory = new ArrayList<>();
        fruitInventory.add(new Fruit("Strawberry"));
        fruitInventory.add(new Fruit("Blueberry"));
        fruitInventory.add(new Fruit("Grape"));
        fruitInventory.add(new Fruit("Peach"));
        
        crops = new ArrayList<>();
        recipes = new ArrayList<>();
        money = 5.00;
    }

    // EFFECTS: returns the user's current jam inventory
    public ArrayList<Jam> getJamInventory() {
        return jamInventory;
    }

    // MODIFIES: this
    // EFFECTS: sets the users current jam inventory
    public void setJamInventory(ArrayList<Jam> jamInventory) {
        this.jamInventory = jamInventory;
    }

    
    // EFFECTS: returns the fruit in the users inventory
    public ArrayList<Fruit> getFruitInventory() {
        return fruitInventory;
    }

    // MODIFIES: this
    // EFFECTS: sets the fruitInventory of the user
    public void setFruitInventory(ArrayList<Fruit> fruitInventory) {
        this.fruitInventory = fruitInventory;
    }

    // EFFECTS: returns the current crops of the user
    public ArrayList<Fruit> getCrops() {
        return crops;
    }

    // MODIFIES: this
    // EFFECTS: sets the current crops of user
    public void setCrops(ArrayList<Fruit> crops) {
        this.crops = crops;
    }

    // EFFECTS: returns the recipes saved by the user
    public ArrayList<Jam> getRecipes() {
        return recipes;
    }

    // MODIFIES: this
    // EFFECTS: sets the recipes of the user
    public void setRecipes(ArrayList<Jam> recipes) {
        this.recipes = recipes;
    }

    // EFFECTS: returns the amount of money the user currently owns
    public double getMoney() {
        return money;
    }

    // MODIFIES: this
    // EFFECTS: sets the amount of money the user currently owns
    public void setMoney(double money) {
        this.money = money;
    }

    // EFFECTS: implementing writable method
    @Override
    public JSONObject toJson() {
        return null; //stub
    }

    // EFFECTS: returns list of jam inventory as a JSON array
    private JSONArray jamInvToJson() {
        return null; //stub
    }

    // EFFECTS: returns list of fruit inventory as a JSON array
    private JSONArray fruitInvToJson() {
        return null; //stub
    }

    // EFFECTS: returns list of crops as a JSON array
    private JSONArray cropsToJson() {
        return null; //stub
    }

    // EFFECTS: returns list of recipes as a JSON array
    private JSONArray recipesToJson() {
        return null; //stub
    }
}
