package ui;

import java.io.FileNotFoundException;

// starts the main game
public class Main {

    // EFFECTS: starts the game loop
    public static void main(String[] args) throws Exception {
        try {
            new JamGameApp();
        } catch (FileNotFoundException e) {
            System.out.println("Load file could not be found!");
        }
        
    }

}
