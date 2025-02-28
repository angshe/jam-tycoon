package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.NoMoney;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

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

    @Test
    void testFruitAmount() {
        inventory.getFruitInventory().add(new Fruit("Strawberry"));
        assertEquals(0, inventory.getFruitInventory().get(0).getQuantity());
        inventory.getFruitInventory().get(0).setQuantity(20);
        assertEquals(20, inventory.getFruitInventory().get(0).getQuantity());
    }

    @Test
    void testGetCropsNeedWatering() {
        Fruit strawberry = new Fruit("Strawberry");
        strawberry.setGrowingStatus(true);
        inventory.getCrops().add(strawberry);
        
        assertEquals(1, jamGame.getCropsNeedWatering());
        strawberry.setWateredStatus(true);
        assertEquals(0, jamGame.getCropsNeedWatering());
    }

    @Test
    void testGetCropsHarvestable() {
        Fruit blueberry = new Fruit("Blueberry");
        blueberry.setGrowingStatus(false); // Ready to be harvested
        inventory.getCrops().add(blueberry);

        assertEquals(1, jamGame.getCropsHarvestable());
        blueberry.setGrowingStatus(true);
        assertEquals(0, jamGame.getCropsHarvestable());
    }

    @Test
    void testWater() {
        Fruit peach = new Fruit("Peach");
        peach.setGrowingStatus(true);
        inventory.getCrops().add(peach);
        
        assertFalse(peach.getWateredStatus());
        jamGame.water();
        assertTrue(peach.getWateredStatus());
    }

    @Test
    void testHarvestCrops() {
        Fruit grape = new Fruit("Grape");
        inventory.getCrops().add(grape);
        assertEquals(grape, inventory.getCrops().get(0));
        grape.setGrowingStatus(false);
        jamGame.harvestCrops();
        assertEquals(1, jamGame.fruitAmount("Grape")); // Harvested fruit increases count
        assertTrue(inventory.getCrops().isEmpty()); // Crop should be removed after harvest
    }

    @Test
    void testSell() {
        Jam jam = new Jam(new Fruit("Strawberry"));
        jam.setPrice(10);
        inventory.getJamInventory().add(jam);
        inventory.setMoney(50);
        gameState.setTotalMoney(100);
        
        jamGame.sell(jam);
        
        assertEquals(60, inventory.getMoney());
        assertEquals(110, gameState.getTotalMoney());
        assertTrue(gameState.getSold().contains(jam));
        assertFalse(inventory.getJamInventory().contains(jam));
    }

    @Test
    void testSpendMoney() {
        inventory.setMoney(5);
        try {
            jamGame.spendMoney(1);
        } catch (NoMoney e) {
            fail("Shouldn't happen");
        }
        assertEquals(3, inventory.getMoney());
        assertEquals(1, inventory.getCrops().size());

        inventory.setMoney(1);
        inventory.setCrops(new ArrayList<>());
        try {
            jamGame.spendMoney(4);
            fail("Exception not thrown");
        } catch (NoMoney e) {
            assertTrue(true);
        }
        assertEquals(1, inventory.getMoney());
        assertEquals(0, inventory.getCrops().size());
    }

}