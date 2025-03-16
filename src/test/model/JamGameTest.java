package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.NoMoney;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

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

        assertEquals(0, jamGame.fruitAmount("Blah"));
    }

    @Test
    void testGetCropsNeedWatering() {
        Fruit strawberry = new Fruit("Strawberry");
        strawberry.setGrowingStatus(true);
        inventory.getCrops().add(strawberry);
        
        assertEquals(1, jamGame.getCropsNeedWatering());
        strawberry.setWateredStatus(true);
        assertEquals(0, jamGame.getCropsNeedWatering());

        inventory.getCrops().get(0).setGrowingStatus(false);
        inventory.getCrops().get(0).setWateredStatus(false);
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

        peach.setWateredStatus(true);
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

        grape.setGrowingStatus(true);
        inventory.getCrops().add(grape);
        jamGame.harvestCrops();
        assertEquals(1, inventory.getCrops().size());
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
            assertEquals(3, inventory.getMoney());
            assertEquals(1, inventory.getCrops().size());
            assertEquals("Strawberry", inventory.getCrops().get(0).getName());
        } catch (NoMoney e) {
            fail();
        }

        inventory.setMoney(0.1);
        try {
            jamGame.spendMoney(1);
            assertEquals(0.1, inventory.getMoney());
            assertEquals(1, inventory.getCrops().size());
            fail();
        } catch (NoMoney e) {
            assertTrue(true);
        }

        inventory.setMoney(5);
        try {
            jamGame.spendMoney(2);
            assertEquals(4, inventory.getMoney());
            assertEquals(2, inventory.getCrops().size());
            assertEquals("Blueberry", inventory.getCrops().get(1).getName());
        } catch (NoMoney e) {
            fail();
        }

        inventory.setMoney(0.1);
        try {
            jamGame.spendMoney(2);
            assertEquals(0.1, inventory.getMoney());
            assertEquals(2, inventory.getCrops().size());
            fail();
        } catch (NoMoney e) {
            assertTrue(true);
        }

        inventory.setMoney(5);
        try {
        jamGame.spendMoney(3);
            assertEquals(5-1.2, inventory.getMoney());
            assertEquals(3, inventory.getCrops().size());
            assertEquals("Grape", inventory.getCrops().get(2).getName());
        } catch (NoMoney e) {
            fail();
        }

        inventory.setMoney(0.1);
        try {
            jamGame.spendMoney(3);
            assertEquals(0.1, inventory.getMoney());
            assertEquals(3, inventory.getCrops().size());
            fail();
        } catch (NoMoney e) {
            assertTrue(true);
        }

        inventory.setMoney(5);
        try {
        jamGame.spendMoney(4);
            assertEquals(0.5, inventory.getMoney());
            assertEquals(4, inventory.getCrops().size());
            assertEquals("Peach", inventory.getCrops().get(3).getName());
        } catch (NoMoney e) {
            fail();
        }

        inventory.setMoney(0.1);
        try {
            jamGame.spendMoney(4);
            assertEquals(0.1, inventory.getMoney());
            assertEquals(4, inventory.getCrops().size());
            fail();
        } catch (NoMoney e) {
            assertTrue(true);
        }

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

    @Test
    void testUpdateJamPrices() {
        inventory.getJamInventory().add(new Jam(new Fruit("Strawberry")));
        inventory.getJamInventory().add(new Jam(new Fruit("Blueberry")));

        gameState.setPromoFruit("Strawberry");
        gameState.setPromoRate(1.5);
        jamGame.updateJamPrices();

        assertEquals(6.0, inventory.getJamInventory().get(0).getPrice(), 0.01);
        assertEquals(2.0, inventory.getJamInventory().get(1).getPrice(), 0.01);
    }

    @Test 
    void testGenerateDailyPromo() {
        // i don't know how to test random :sob:
    }

    @Test
    void testMetQuota() {
        try {
            gameState.setDays(7);
            gameState.setQuota(3);
            jamGame.metQuota();
            fail();
        } catch (NoMoney e) {
            assertTrue(true);
        }

        try {
            gameState.setDays(7);
            gameState.setQuota(0);
            jamGame.metQuota();
        } catch (NoMoney e) {
            fail();
        }

        try {
            gameState.setDays(1);
            gameState.setWeeks(2);
            gameState.setQuota(0);
            jamGame.metQuota();
            assertEquals(15, gameState.getQuota());
        } catch (NoMoney e) {
            fail();
        }

        try {
            gameState.setDays(3);
            gameState.setQuota(5);
            gameState.setWeeks(2);
            jamGame.metQuota();
            assertEquals(5, gameState.getQuota());
        } catch (NoMoney e) {
            fail();
        }
    }

    @Test
    void testUpdateDate() {
        gameState.setWeeks(2);
        gameState.setDays(5);
        jamGame.updateDate();
        assertEquals(2, gameState.getWeeks());
        assertEquals(6, gameState.getDays());
    }

    @Test
    void testUpdateCrops() {
        Fruit strawberry = new Fruit("Strawberry");
        strawberry.setWateredStatus(true);
        inventory.getCrops().add(strawberry);
        
        jamGame.updateCrops();
        
        assertEquals(2, strawberry.getDaysGrown());
        assertFalse(strawberry.getWateredStatus());
        assertTrue(strawberry.getGrowingStatus());

        Fruit grape = new Fruit("Grape");
        grape.setWateredStatus(true);
        grape.setDaysGrown(2);
        inventory.getCrops().add(grape);
        
        jamGame.updateCrops();
        
        assertEquals(3, grape.getDaysGrown());
        assertFalse(grape.getWateredStatus());
        assertFalse(grape.getGrowingStatus());
    }

    @Test
    void testPayBills() {
        try {
            inventory.setMoney(0);
            gameState.setQuota(10);
            jamGame.payBills();
            fail();
        } catch (NoMoney e) {
            assertTrue(true);
        }

        try {
            inventory.setMoney(20);
            gameState.setQuota(10);
            jamGame.payBills();
            assertEquals(10, inventory.getMoney());
            assertEquals(0, gameState.getQuota());
        } catch (NoMoney e) {
            fail();
        }
    }

}