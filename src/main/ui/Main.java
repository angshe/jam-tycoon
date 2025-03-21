package ui;

import java.io.FileNotFoundException;

import javax.swing.SwingUtilities;

// starts the main game
public class Main {

    // EFFECTS: starts the game loop
    public static void main(String[] args) throws Exception {
        try {
            JamGameApp jamGame = new JamGameApp();
            JamGameGUI jamGUI = new JamGameGUI(jamGame);
            SwingUtilities.invokeLater(() -> jamGUI.setVisible(true));
        } catch (FileNotFoundException e) {
            System.out.println("Save file could not be found!");
        }
        
    }

}
