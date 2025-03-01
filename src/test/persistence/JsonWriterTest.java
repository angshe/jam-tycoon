package persistence;

import model.Fruit;
import model.GameState;
import model.Inventory;
import model.Jam;
import model.JamGame;

import org.json.JSONArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest {

    private JamGame jamGame;

    @BeforeEach
    void setup() {
        jamGame = new JamGame(new GameState(), new Inventory());
    }

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/illegalfilename\0;.json");
            writer.open();
            fail();
        } catch (IOException e) {
            assertTrue(true);
        }
    }

    @Test
    void testWriterEmptyJamGame() {
        try {
            JsonWriter writer = new JsonWriter("testEmptyWriter.json");
            writer.open();
            writer.write(jamGame);
            writer.close();

            JsonReader reader = new JsonReader("./data/testEmptyWriter.json");
            jamGame = reader.read();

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
    void testWriterGeneralJamGame() {
        try {
            // added jam to recipes and inventory. added fruit to crops
            Inventory inventory = jamGame.getInv();

            Fruit f1 = new Fruit("Peach");
            f1.setQuantity(1);
            f1.setDaysGrown(1);
            Fruit f2 = new Fruit("Blueberry");
            f2.setQuantity(2);
            f2.setDaysGrown(1);
            Jam jam = new Jam(f1, f2);
            inventory.getRecipes().add(jam);

            inventory.setMoney(10);
            inventory.getFruitInventory().get(0).setQuantity(30);
            inventory.getFruitInventory().get(0).setDaysGrown(1);
            inventory.getFruitInventory().get(1).setQuantity(2);
            inventory.getFruitInventory().get(1).setDaysGrown(1);
            inventory.getFruitInventory().get(3).setQuantity(1);
            inventory.getFruitInventory().get(3).setDaysGrown(1);

            inventory.getCrops().add(new Fruit("Strawberry"));
            inventory.getCrops().add(new Fruit("Strawberry"));
            inventory.getCrops().add(new Fruit("Grape"));

            inventory.getJamInventory().add(jam);

            GameState gameState = jamGame.getGameState();

            gameState.setPromoFruit("Peach");
            gameState.setPromoRate(1.9);
            
            JsonWriter writer = new JsonWriter("./data/testGeneralWriter.json");
            writer.open();
            writer.write(jamGame);
            writer.close();

            JsonReader reader = new JsonReader("./data/testGeneralWriter.json");
            jamGame = reader.read();

            assertEquals(10, inventory.getMoney());
            assertEquals(1, inventory.getRecipes().size());
            assertEquals(8.4, inventory.getRecipes().get(0).getPrice(), 0.0001);
            assertEquals(0, inventory.getRecipes().get(0).getDaysMade());
            assertEquals(1, inventory.getRecipes().get(0).getPromotion());
            assertEquals(2, inventory.getRecipes().get(0).getFlavours().size());
            
            Fruit flavour1 = inventory.getRecipes().get(0).getFlavours().get(0);
            assertEquals("Peach", flavour1.getName());
            assertEquals(6, flavour1.getGrowTime());
            assertEquals(1, flavour1.getDaysGrown());
            assertEquals(4.5, flavour1.getValue(), 0.0001);
            assertEquals(1, flavour1.getQuantity());
            assertTrue(flavour1.getGrowingStatus());
            assertFalse(flavour1.getWateredStatus());
            
            Fruit flavour2 = inventory.getRecipes().get(0).getFlavours().get(1);
            assertEquals("Blueberry", flavour2.getName());
            assertEquals(1, flavour2.getGrowTime());
            assertEquals(1.0, flavour2.getValue(), 0.0001);
            assertEquals(2, flavour2.getQuantity());
            assertTrue(flavour2.getGrowingStatus());
            assertFalse(flavour2.getWateredStatus());

            Fruit fruit1 = inventory.getFruitInventory().get(0);
            assertEquals("Strawberry", fruit1.getName());
            assertEquals(3, fruit1.getGrowTime());
            assertEquals(1, fruit1.getDaysGrown());
            assertEquals(2, fruit1.getValue(), 0.0001);
            assertEquals(30, fruit1.getQuantity());
            assertTrue(fruit1.getGrowingStatus());
            assertFalse(fruit1.getWateredStatus());

            Fruit fruit2 = inventory.getFruitInventory().get(1);
            assertEquals("Blueberry", fruit2.getName());
            assertEquals(1, fruit2.getGrowTime());
            assertEquals(1.0, fruit2.getValue(), 0.0001);
            assertEquals(2, fruit2.getQuantity());
            assertTrue(fruit2.getGrowingStatus());
            assertFalse(fruit2.getWateredStatus());

            Fruit fruit3 = inventory.getFruitInventory().get(3);
            assertEquals("Peach", fruit3.getName());
            assertEquals(6, fruit3.getGrowTime());
            assertEquals(1, fruit3.getDaysGrown());
            assertEquals(4.5, fruit3.getValue(), 0.0001);
            assertEquals(1, fruit3.getQuantity());
            assertTrue(fruit3.getGrowingStatus());
            assertFalse(fruit3.getWateredStatus());

            assertEquals("Strawberry", inventory.getCrops().get(0).getName());
            assertEquals(1, inventory.getCrops().get(0).getDaysGrown());
            assertTrue(inventory.getCrops().get(0).getGrowingStatus());
            assertFalse(inventory.getCrops().get(0).getWateredStatus());

            assertEquals("Grape", inventory.getCrops().get(2).getName());
            assertEquals(1, inventory.getCrops().get(2).getDaysGrown());
            assertTrue(inventory.getCrops().get(2).getGrowingStatus());
            assertFalse(inventory.getCrops().get(2).getWateredStatus());

            assertEquals(1, gameState.getWeeks());
            assertEquals("Peach", gameState.getPromoFruit());
            assertEquals(1.9, gameState.getPromoRate());
            assertEquals(5, gameState.getQuota());
            assertEquals(1, gameState.getDays());
            assertEquals(5, gameState.getTotalMoney());
            assertTrue(gameState.getSold().isEmpty());
        } catch (IOException e) {
            fail();
        }
    }

    @Test
    void testSoldWriter() {
        try {
            ArrayList<Jam> sold = jamGame.getGameState().getSold();
            jamGame.getGameState().setPromoFruit("Peach");

            Fruit f1 = new Fruit("Peach");
            f1.setQuantity(1);
            f1.setDaysGrown(1);
            Fruit f2 = new Fruit("Blueberry");
            f2.setQuantity(2);
            f2.setDaysGrown(1);
            Fruit f3 = new Fruit("Grape");
            f3.setQuantity(1);
            f3.setDaysGrown(1);
            Jam jam1 = new Jam(f1);
            Jam jam2 = new Jam(f1, f2, f3);
            sold.add(jam1);
            sold.add(jam2);
            
            JsonWriter writer = new JsonWriter("./data/testMultipleSoldReader.json");
            writer.open();
            writer.write(jamGame);
            writer.close();

            JsonReader reader = new JsonReader("./data/testMultipleSoldReader.json");
            jamGame = reader.read();

            // jam1
            assertEquals(2, sold.size());
            assertEquals(9, sold.get(0).getPrice(), 0.0001);
            assertEquals(0, sold.get(0).getDaysMade());
            assertEquals(1, sold.get(0).getPromotion());
            assertEquals(1, sold.get(0).getFlavours().size());
            
            Fruit flavour1 = sold.get(0).getFlavours().get(0);
            assertEquals("Peach", flavour1.getName());
            assertEquals(6, flavour1.getGrowTime());
            assertEquals(1, flavour1.getDaysGrown());
            assertEquals(4.5, flavour1.getValue(), 0.0001);
            assertEquals(1, flavour1.getQuantity());
            assertTrue(flavour1.getGrowingStatus());
            assertFalse(flavour1.getWateredStatus());
            
            // jam2
            assertEquals(5.85, sold.get(1).getPrice(), 0.0001);
            assertEquals(0, sold.get(1).getDaysMade());
            assertEquals(1, sold.get(1).getPromotion());
            assertEquals(3, sold.get(1).getFlavours().size());

            flavour1 = sold.get(1).getFlavours().get(0);
            assertEquals("Peach", flavour1.getName());
            assertEquals(6, flavour1.getGrowTime());
            assertEquals(1, flavour1.getDaysGrown());
            assertEquals(4.5, flavour1.getValue(), 0.0001);
            assertEquals(1, flavour1.getQuantity());
            assertTrue(flavour1.getGrowingStatus());
            assertFalse(flavour1.getWateredStatus());

            Fruit flavour2 = sold.get(1).getFlavours().get(1);
            assertEquals("Blueberry", flavour2.getName());
            assertEquals(1, flavour2.getGrowTime());
            assertEquals(1.0, flavour2.getValue(), 0.0001);
            assertEquals(2, flavour2.getQuantity());
            assertTrue(flavour2.getGrowingStatus());
            assertFalse(flavour2.getWateredStatus());

            Fruit flavour3 = sold.get(1).getFlavours().get(2);
            assertEquals("Grape", flavour3.getName());
            assertEquals(2, flavour3.getGrowTime());
            assertEquals(1.2, flavour3.getValue(), 0.0001);
            assertEquals(1, flavour3.getQuantity());
            assertTrue(flavour3.getGrowingStatus());
            assertFalse(flavour3.getWateredStatus());
        } catch (IOException e) {
            fail();
        }
    }
}
