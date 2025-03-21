package ui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import exceptions.NoMoney;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

public class JamGameGUI extends JFrame {
    private JLabel label;
    private JButton button;
    private JPanel infoPanel;
    private JPanel panel1;
    private JPanel panel2;
    private JamGameApp jamGame;

    // EFFECTS: initializes jamgame's gui
    public JamGameGUI(JamGameApp jamGame) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: constructs the starting menu gui
    public void start() {
        //stub

    }

    // EFFECTS: displays the buttons on the main menu
    public void mainMenu() {
        //stub

    }

    // // EFFECTS: displays the kitchen menu
    // public void kitchenMenu() {
   
    // }

    // // EFFECTS: displays the cellar menu
    // public void cellarMenu() {
        
    // }

    // EFFECTS: displays the greenhouse menu
    public void greenhouseMenu() {
        
    }

    // EFFECTS: displays the store menu
    public void storeMenu() {
        //stub
    }

    // EFFECTS: menu to buy seeds
    public void seedMenu() {
        //stub
    }

    // EFFECTS: creates the strawberry and blueberry buttons for the seed menu
    public void seedMenuButtons1() {
        //stub
    }

    // EFFECTS: creates the grape and peach buttons for the seed menu
    public void seedMenuButtons2() {
        //stub
    }

    // // EFFECTS: displays the bedroom menu
    // public void bedroomMenu() {
        
    // }

    // EFFECTS: displays the save menu
    public void saveMenu() {
        //stub
    }

    // EFFECTS: displays the load menu
    public void loadMenu() {
        //stub
    }

    // EFFECTS: displays the title for each menu
    public void displayInfo(String title) {
        //stub
    }

    // EFFECTS: resets and clears the menus
    public void clearMenu() {
        //stub
    }

    // EFFECTS: takes in a text and makes a button labelled with that text
    public JButton makeButton(String text) {
        return null; //stub
    }
}