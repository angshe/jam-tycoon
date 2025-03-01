package persistence;

import model.Fruit;
import model.GameState;
import model.Inventory;
import model.Jam;
import model.JamGame;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/nonExistentFile.json");
        try {
            JamGame jamGame = reader.read();
            fail();
        } catch (IOException e) {
            assertTrue(true);
        }
    }

    @Test
    void testReaderEmptyJamGame() {
        JsonReader reader = new JsonReader("./data/testEmptyReader.json");
        try {
            JamGame jamGame = reader.read();
            assertEquals(0, jamGame.getSaveName());
            
            GameState gameState = jamGame.getGameState();
            assertEquals(1, gameState.getWeeks());
            assertEquals("Strawberry", gameState.getPromoFruit());
            assertEquals(1.71, gameState.getPromoRate());
            assertEquals(5, gameState.getQuota());
            assertEquals(1, gameState.getDays());
            assertEquals(5, gameState.getTotalMoney());
            assertTrue(gameState.getSold().isEmpty());
            
            Inventory inventory = jamGame.getInv();
            assertEquals(5, inventory.getMoney());
            assertTrue(inventory.getRecipes().isEmpty());
            assertTrue(inventory.getJamInventory().isEmpty());
            assertTrue(inventory.getCrops().isEmpty());
            assertEquals(4, inventory.getFruitInventory().size());
            
            Fruit strawberry = inventory.getFruitInventory().get(0);
            assertEquals("Strawberry", strawberry.getName());
            assertEquals(0, strawberry.getQuantity());
            assertEquals(3, strawberry.getGrowTime());
            assertEquals(1, strawberry.getDaysGrown());
            assertEquals(2, strawberry.getValue());
            assertTrue(strawberry.getGrowingStatus());
            assertFalse(strawberry.getWateredStatus());
        } catch (IOException e) {
            fail();
        }
    }

    @Test
    void testReaderGeneralJamGame() {
        JsonReader reader = new JsonReader("./data/testGeneralReader.json");
        try {
            JamGame jamGame = reader.read();
            assertEquals(0, jamGame.getSaveName());
            
            GameState gameState = jamGame.getGameState();
            assertEquals(1, gameState.getDays());
            assertEquals(1, gameState.getWeeks());
            assertEquals("Peach", gameState.getPromoFruit());
            assertEquals(1.9, gameState.getPromoRate(), 0.0001);
            assertEquals(5, gameState.getQuota(), 0.0001);
            assertEquals(5, gameState.getTotalMoney(), 0.0001);
            assertEquals("Peach", gameState.getSold().get(0).getFlavours().get(0).getName());
            assertEquals("Blueberry", gameState.getSold().get(0).getFlavours().get(1).getName());
            assertEquals(7.56, gameState.getSold().get(0).getPrice(), 0.0001);
            
            Inventory inventory = jamGame.getInv();
            assertEquals(10, inventory.getMoney(), 0.0001);
            assertEquals(4, inventory.getFruitInventory().size());
            assertEquals(3, inventory.getCrops().size());
            
            assertEquals("Strawberry", inventory.getFruitInventory().get(0).getName());
            assertEquals(30, inventory.getFruitInventory().get(0).getQuantity());
        } catch (IOException e) {
            fail();
        }
    }

    @Test
        void testOneJamFlavour() {
            JsonReader reader = new JsonReader("./data/testMultipleSoldReader.json");
            try {
                JamGame jamGame = reader.read();
                GameState gameState = jamGame.getGameState();
            
                Fruit flavour1 = gameState.getSold().get(0).getFlavours().get(0);
                assertEquals("Peach", flavour1.getName());
                assertEquals(6, flavour1.getGrowTime());
                assertEquals(1, flavour1.getDaysGrown());
                assertEquals(4.5, flavour1.getValue(), 0.0001);
                assertEquals(1, flavour1.getQuantity());
                assertTrue(flavour1.getGrowingStatus());
                assertFalse(flavour1.getWateredStatus());

                assertEquals(9, gameState.getSold().get(0).getPrice(), 0.0001);
                assertEquals(0, gameState.getSold().get(0).getDaysMade());
                assertEquals(1, gameState.getSold().get(0).getPromotion());
                assertEquals(1, gameState.getSold().get(0).getFlavours().size());
            } catch (IOException e) {
                fail();
            }
        }

        @Test
        void testTwoJamFlavours() {
            JsonReader reader = new JsonReader("./data/testMultipleSoldReader.json");
            try {
                JamGame jamGame = reader.read();
                GameState gameState = jamGame.getGameState();
        
                Fruit flavour1 = gameState.getSold().get(1).getFlavours().get(0);
                assertEquals("Peach", flavour1.getName());
                assertEquals(6, flavour1.getGrowTime());
                assertEquals(1, flavour1.getDaysGrown());
                assertEquals(4.5, flavour1.getValue(), 0.0001);
                assertEquals(1, flavour1.getQuantity());
                assertTrue(flavour1.getGrowingStatus());
                assertFalse(flavour1.getWateredStatus());
                
                Fruit flavour2 = gameState.getSold().get(1).getFlavours().get(1);
                assertEquals("Blueberry", flavour2.getName());
                assertEquals(1, flavour2.getGrowTime());
                assertEquals(1.0, flavour2.getValue(), 0.0001);
                assertEquals(2, flavour2.getQuantity());
                assertTrue(flavour2.getGrowingStatus());
                assertFalse(flavour2.getWateredStatus());

                Fruit flavour3 = gameState.getSold().get(1).getFlavours().get(2);
                assertEquals("Grape", flavour3.getName());
                assertEquals(2, flavour3.getGrowTime());
                assertEquals(1, flavour3.getDaysGrown());
                assertEquals(1.2, flavour3.getValue(), 0.0001);
                assertEquals(1, flavour3.getQuantity());
                assertTrue(flavour3.getGrowingStatus());
                assertFalse(flavour3.getWateredStatus());

                assertEquals(5.85, gameState.getSold().get(1).getPrice(), 0.0001);
                assertEquals(0, gameState.getSold().get(1).getDaysMade());
                assertEquals(1, gameState.getSold().get(1).getPromotion());
                assertEquals(3, gameState.getSold().get(1).getFlavours().size());
            } catch (IOException e) {
                fail();
            }
        }
}