package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FruitTest {

    private Fruit strawb;
    private Fruit blueberry;
    private Fruit grape;
    private Fruit peach;

    @BeforeEach
    void setup() {
        strawb = new Fruit("Strawberry");
        blueberry = new Fruit("Blueberry");
        grape = new Fruit("Grape");
        peach = new Fruit("Peach");

    }

    @Test
    void testFruit() {
        assertEquals("Strawberry", strawb.getName());
        assertEquals(true, strawb.getGrowingStatus());
        assertEquals(false, strawb.getWateredStatus());
        assertEquals(2, strawb.getValue());
        assertEquals(3, strawb.getGrowTime());
        assertEquals(0, strawb.getDaysGrown());

        assertEquals("Blueberry", blueberry.getName());
        assertEquals(true, blueberry.getGrowingStatus());
        assertEquals(false, blueberry.getWateredStatus());
        assertEquals(1, blueberry.getValue());
        assertEquals(1, blueberry.getGrowTime());
        assertEquals(0, blueberry.getDaysGrown());

        assertEquals("Grape", grape.getName());
        assertEquals(true, grape.getGrowingStatus());
        assertEquals(false, grape.getWateredStatus());
        assertEquals(1.2, grape.getValue());
        assertEquals(2, grape.getGrowTime());
        assertEquals(0, grape.getDaysGrown());

        assertEquals("Peach", peach.getName());
        assertEquals(true, peach.getGrowingStatus());
        assertEquals(false, peach.getWateredStatus());
        assertEquals(4.5, peach.getValue());
        assertEquals(6, peach.getGrowTime());
        assertEquals(0, peach.getDaysGrown());
    }

    @Test
    void testGetGrowingStatus() {
        assertEquals(false, peach.getGrowingStatus());
        peach.setGrowingStatus(true);
        assertEquals(true, peach.getGrowingStatus());
    }

    @Test
    void testSetGrowingStatus() {
        assertEquals(false, peach.getGrowingStatus());
        peach.setGrowingStatus(false);
        assertEquals(false, peach.getGrowingStatus());
        
        peach.setGrowingStatus(true);
        assertEquals(true, peach.getGrowingStatus());
        peach.setGrowingStatus(true);
        assertEquals(true, peach.getGrowingStatus());
    }

    @Test
    void testGetWateredStatus() {
        assertFalse(peach.getWateredStatus());
        peach.setWateredStatus(true);
        assertTrue(peach.getWateredStatus());
    }

    @Test
    void testSetWateredStatus() {
        assertFalse(peach.getWateredStatus());
        peach.setWateredStatus(false);
        assertFalse(peach.getWateredStatus());

        peach.setWateredStatus(true);
        assertTrue(peach.getWateredStatus());
        peach.setWateredStatus(true);
        assertTrue(peach.getWateredStatus());
        
    }

    @Test
    void testGetName() {
        assertEquals("Peach", peach.getName());
        assertEquals("Strawberry", strawb.getName());
    }

    @Test
    void testSetName() {
        assertEquals("Peach", peach.getName());
        peach.setName("Peach");
        assertEquals("Peach", peach.getName());

        peach.setName("a");
        assertEquals("a", peach.getName());
    }

    @Test
    void testGetValue() {
        assertEquals(4.5, peach.getValue());
        assertEquals(2, strawb.getValue());
    }

    @Test
    void testSetValue() {
        assertEquals(4.5, peach.getValue());
        peach.setValue(4.5);
        assertEquals(4.5, peach.getValue());

        peach.setValue(1);
        assertEquals(1, peach.getValue());
    }
    
    @Test
    void testGetGrowTime() {
        assertEquals(3, strawb.getGrowTime());
        assertEquals(1, blueberry.getGrowTime());
    }

    @Test
    void testSetGrowTime() {
        assertEquals(3, strawb.getGrowTime());
        strawb.setGrowTime(3);
        assertEquals(3, strawb.getGrowTime());

        strawb.setGrowTime(1);
        assertEquals(1, strawb.getGrowTime());
    }

    @Test
    void testGetDaysGrown() {
        assertEquals(0, peach.getGrowTime());
        peach.setDaysGrown(1);
        assertEquals(1, peach.getGrowTime());
    }

    @Test
    void testSetDaysGrown() {
        assertEquals(0, peach.getGrowTime());
        peach.setDaysGrown(0);
        assertEquals(0, peach.getGrowTime());

        peach.setDaysGrown(1);
        assertEquals(1, peach.getGrowTime());
    }
}
