package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JamGameTest {

    private JamGame jamGame;
    private GameState gameState;
    private Inventory inventory;

    @BeforeEach
    void setUp() {
        gameState = new GameState();
        inventory = new Inventory();
        jamGame = new JamGame(gameState, inventory);
    }

    @Test
    void testGetGameState() {
        assertEquals(gameState, jamGame.getGameState());
    }

    @Test
    void testSetGameState() {
        GameState newGameState = new GameState();
        jamGame.setGameState(newGameState);
        assertEquals(newGameState, jamGame.getGameState());
    }

    @Test
    void testGetInventory() {
        assertEquals(inventory, jamGame.getInv());
    }

    @Test
    void testSetInventory() {
        Inventory newInventory = new Inventory();
        jamGame.setInv(newInventory);
        assertEquals(newInventory, jamGame.getInv());
    }
}