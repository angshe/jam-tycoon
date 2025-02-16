package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FruitTest {

    private Fruit strawb;

    @BeforeEach
    void setup() {
        strawb = new Fruit("Strawberry");
    }

    void testFruit() {
        assertEquals("Strawberry", strawb.getName());
        assertEquals(null, null);
    }

    void testGetGrowingStatus() {
        
    }

    void testSetGrowingStatus() {
        
    }

    void testGetWateredStatus() {
        
    }

    void testSetWateredStatus() {
        
    }

    void testGetName() {
        
    }

    void testSetName() {
        
    }

    void testGetValue() {
        
    }

    void testSetValue() {
        
    }

    void testGetGrowTime() {
        
    }

    void testSetGrowTime() {
        
    }

    void testGetDaysGrown() {
        
    }

    void testSetDaysGrown() {
        
    }
}
