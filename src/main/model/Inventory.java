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

    
    // EFFECTS:
    public ArrayList<Fruit> getFruitInventory() {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS:
    public void setFruitInventory(ArrayList<Fruit> fruitInventory) {
        //stub
    }

    // EFFECTS:
    public ArrayList<Fruit> getCrops() {
        return null; //stub
    }

    // MODIFIES:
    // EFFECTS:
    public void setCrops(ArrayList<Fruit> crops) {
        //stub
    }

    // EFFECTS:
    public ArrayList<Jam> getRecipes() {
        return null; //stub
    }

    // MODIFIES:
    // EFFECTS:
    public void setRecipes(ArrayList<Jam> recipes) {
        //stub
    }

    // EFFECTS:
    public double getMoney() {
        return 0; //stub
    }

    // MODIFIES:
    // EFFECTS:
    public void setMoney(double money) {
        //stub
    }
}
