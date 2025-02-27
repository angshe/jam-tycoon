package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class InventoryTest {
    Inventory test;

    @BeforeEach
    void setup() {
        test = new Inventory();
    }

    @Test
    void testInventory() {
        assertEquals(new ArrayList<>(), test.getJamInventory());
        assertEquals(new ArrayList<>(), test.getFruitInventory());
        assertEquals(new ArrayList<>(), test.getCrops());
        assertEquals(new ArrayList<>(), test.getRecipes());
        assertEquals(5, test.getMoney(), 0.0001);
    }

    @Test
    void testGetJamInventory() {
        assertEquals(new ArrayList<>(), test.getJamInventory());
    }

    @Test
    void testSetJamInventory() {
        assertEquals(new ArrayList<>(), test.getJamInventory());
        test.setJamInventory(new ArrayList<>());
        assertEquals(new ArrayList<>(), test.getJamInventory());

        ArrayList<Jam> jam = new ArrayList<>();
        jam.add(new Jam(new Fruit("Strawberry")));
        test.setJamInventory(jam);
        assertEquals(jam, test.getJamInventory());
    }

    @Test
    void testGetFruitInventory() {
        assertEquals(new ArrayList<>(), test.getFruitInventory());
    }

    @Test
    void testSetFruitInventory() {
        assertEquals(new ArrayList<>(), test.getFruitInventory());
        test.setFruitInventory(new ArrayList<>());
        assertEquals(new ArrayList<>(), test.getFruitInventory());

        ArrayList<Fruit> fruit = new ArrayList<>();
        fruit.add(new Fruit("Strawberry"));
        test.setFruitInventory(fruit);
        assertEquals(fruit, test.getFruitInventory());
    }

    @Test
    void testGetCrops() {
        assertEquals(new ArrayList<>(), test.getCrops());
    }

    @Test
    void testSetCrops() {
        assertEquals(new ArrayList<>(), test.getCrops());
        test.setCrops(new ArrayList<>());
        assertEquals(new ArrayList<>(), test.getCrops());

        ArrayList<Fruit> fruit = new ArrayList<>();
        fruit.add(new Fruit("Strawberry"));
        test.setCrops(fruit);
        assertEquals(fruit, test.getCrops());
    }

    @Test
    void testGetRecipes() {
        assertEquals(new ArrayList<>(), test.getRecipes());
    }

    @Test
    void testSetRecipes() {
        assertEquals(new ArrayList<>(), test.getRecipes());
        test.setRecipes(new ArrayList<>());
        assertEquals(new ArrayList<>(), test.getRecipes());

        ArrayList<Jam> jam = new ArrayList<>();
        jam.add(new Jam(new Fruit("Strawberry")));
        test.setRecipes(jam);
        assertEquals(jam, test.getRecipes());
    }

    @Test
    void testGetMoney() {
        assertEquals(5, test.getMoney(), 0.0001);;
    }

    @Test
    void testSetMoney() {
        assertEquals(5, test.getMoney(), 0.0001);
        test.setMoney(5);
        assertEquals(5, test.getMoney(), 0.0001);
        test.setMoney(10);
        assertEquals(10, test.getMoney(), 0.0001);
    }
}