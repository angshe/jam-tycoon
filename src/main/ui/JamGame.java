package ui;

import model.Fruit;
import model.Jam;

import java.util.Scanner;
import java.util.ArrayList;

// a game where you make and sell jam
public class JamGame {
    private int days;
    private int weeks;

    private Scanner scanner;
    private boolean isRunning;

    private ArrayList<Jam> cellarStorage;
    private ArrayList<Jam> jamInventory;
    private ArrayList<Fruit> fruitInventory;
    private ArrayList<Jam> recipes;
    private int money;
    private int quota;

    // EFFECTS: creates the JamGame object in the console
    public JamGame() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: initializes the application
    public void Init() {
        //stub
    }

    // EFFECTS: displays the main menu's commands
    public void Menu() {
        //stub
    }

    // EFFECTS: handles the user inputs in the main menu
    public void HandleMenu() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: retreive or store jam
    public void Cellar() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: make jam and store the recipe
    public void Kitchen() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: plant and harvest crops
    public void Greenhouse() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: sell jam or buy crops
    public void Store() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: pass the day
    public void Bedroom() {
        //stub
    }
    
    // MODIFIES: this
    // EFFECTS: ends the program
    public void Quit() {
        //stub
    }
}
