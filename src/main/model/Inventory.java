package model;

import java.util.ArrayList;

// a class which preserves all of the items in a user's inventory
public class Inventory {
    private ArrayList<Jam> jamInventory;
    private ArrayList<Fruit> fruitInventory;
    private ArrayList<Fruit> crops;
    private ArrayList<Jam> recipes;
    private double money;

    // EFFECTS: inventory constructor
    public Inventory() {
        //stub
    }

    // EFFECTS: returns the user's current jam inventory
    public ArrayList<Jam> getJamInventory() {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the users current jam inventory
    public void setJamInventory(ArrayList<Jam> jamInventory) {
        //stub
    }

    
    // EFFECTS: returns the fruit in the users inventory
    public ArrayList<Fruit> getFruitInventory() {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the fruitInventory of the user
    public void setFruitInventory(ArrayList<Fruit> fruitInventory) {
        //stub
    }

    // EFFECTS: returns the current crops of the user
    public ArrayList<Fruit> getCrops() {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the current crops of user
    public void setCrops(ArrayList<Fruit> crops) {
        //stub
    }

    // EFFECTS: returns the recipes saved by the user
    public ArrayList<Jam> getRecipes() {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the recipes of the user
    public void setRecipes(ArrayList<Jam> recipes) {
        //stub
    }

    // EFFECTS: returns the amount of money the user currently owns
    public double getMoney() {
        return 0; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the amount of money the user currently owns
    public void setMoney(double money) {
        //stub
    }
}
