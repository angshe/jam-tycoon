package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

// tests for the Jam class
public class JamTest {

    private Fruit strawb;
    private Fruit blueberry;
    private Fruit grape;

    private Jam strawbJam;
    private Jam strawBluebJam;
    private Jam strawBlueGraJam;
    private Jam blankJam;


    @BeforeEach
    void setUp() {
        strawb = new Fruit("Strawberry");
        blueberry = new Fruit("Blueberry");
        grape = new Fruit("Grape");

        strawbJam = new Jam(strawb, 50);
        strawBluebJam = new Jam(strawb, blueberry, 75);
        strawBlueGraJam = new Jam(strawb, blueberry, grape, 0);
    }

    @Test
    void testJam() {
        assertEquals(strawb, strawbJam.getFlavours().get(0));
        assertEquals(50, strawbJam.getSugar(), 0.001);
        assertEquals(0, strawbJam.getDaysMade());
    
        assertEquals(strawb, strawBluebJam.getFlavours().get(0));
        assertEquals(blueberry, strawBluebJam.getFlavours().get(1));
        assertEquals(75, strawBluebJam.getSugar(), 0.001);
        assertEquals(0, strawBluebJam.getDaysMade());
   
        assertEquals(strawb, strawBlueGraJam.getFlavours().get(0));
        assertEquals(blueberry, strawBlueGraJam.getFlavours().get(1));
        assertEquals(grape, strawBlueGraJam.getFlavours().get(2));
        assertEquals(0, strawBlueGraJam.getSugar(), 0.001);
        assertEquals(0, strawBlueGraJam.getDaysMade());
    }

    @Test
    void testGetFlavours() {
        assertEquals(strawb, strawbJam.getFlavours().get(0));
        assertEquals(1, strawbJam.getFlavours().size());

        assertEquals(strawb, strawBluebJam.getFlavours().get(0));
        assertEquals(blueberry, strawBluebJam.getFlavours().get(1));
        assertEquals(2, strawBluebJam.getFlavours().size());

        assertEquals(strawb, strawBlueGraJam.getFlavours().get(0));
        assertEquals(blueberry, strawBlueGraJam.getFlavours().get(1));
        assertEquals(grape, strawBlueGraJam.getFlavours().get(2));
        assertEquals(3, strawBlueGraJam.getFlavours().size());
    }

    @Test 
    void testSetFlavours() {
        assertEquals(strawb, strawbJam.getFlavours().get(0));

        ArrayList<Fruit> test = new ArrayList<>();
        test.add(blueberry);

        strawbJam.setFlavours(test);
        assertEquals(blueberry, strawbJam.getFlavours().get(0));

        // add a method for adding flavours
        // add a method for removing flavours
    }

    @Test
    void testAddFlavours() {
        assertEquals(strawb, strawbJam.getFlavours().get(0));
        strawbJam.addFlavours(blueberry);
        assertEquals(blueberry, strawbJam.getFlavours().get(1));
        assertEquals(2, strawbJam.getFlavours().size());

        // if it's a duplicate flavour
        strawbJam.addFlavours(blueberry);
        assertEquals(blueberry, strawbJam.getFlavours().get(1));
        assertEquals(2, strawbJam.getFlavours().size());
    }

    @Test
    void testRemoveFlavours() {
        // must be 2 or more flavours else can't remove
        assertEquals(strawb, strawbJam.getFlavours().get(0));
        strawbJam.removeFlavours(strawb);
        assertEquals(strawb, strawbJam.getFlavours().get(0));
        assertEquals(1, strawbJam.getFlavours().size());

        // remove from end of list
        strawbJam.addFlavours(blueberry);
        strawbJam.removeFlavours(blueberry);
        assertEquals(strawb, strawbJam.getFlavours().get(0));
        assertEquals(1, strawbJam.getFlavours().size());

        // remove from start of list
        strawbJam.addFlavours(blueberry);
        strawbJam.removeFlavours(strawb);
        assertEquals(blueberry, strawbJam.getFlavours().get(0));
        assertEquals(1, strawbJam.getFlavours().size());

        // removing a fruit that's not there does nothing
        strawbJam.addFlavours(strawb);
        strawbJam.removeFlavours(grape);
        assertEquals(blueberry, strawbJam.getFlavours().get(0));
        assertEquals(2, strawbJam.getFlavours().size());
    }

    @Test
    void testGetPrice() {
        // strawberry jam without modifiers is $4
        assertEquals(4, strawbJam.getPrice(), 0.001);

        assertEquals((5.5*.8), strawBluebJam.getPrice(), 0.001);

        // 1.5x boost
        strawbJam.setPromotion(1.5);
        assertEquals(4*1.5, strawbJam.getPrice(), 0.001);

        // 0.5x tank
        strawbJam.setPromotion(1);
        strawbJam.setPromotion(0.5);
        assertEquals(4*0.5, strawbJam.getPrice(), 0.001);

        // after a week the jam decreases in value by 0.1
        strawbJam.setPromotion(1);
        strawbJam.setDaysMade(7);
        assertEquals(4*0.9, strawbJam.getPrice(), 0.001);
    }

    @Test
    void testSetPrice() {
        assertEquals(4, strawbJam.getPrice(), 0.001);
        strawbJam.setPrice(4);
        assertEquals(4, strawbJam.getPrice(), 0.001);

        strawbJam.setPrice(2);
        assertEquals(2, strawbJam.getPrice(), 0.001);

        // 1.5x boost
        strawbJam.setPrice(4);
        strawbJam.setPromotion(1.5);
        assertEquals(4*1.5, strawbJam.getPrice(), 0.001);

        // 0.5x tank
        strawbJam.setPromotion(1);
        strawbJam.setPromotion(0.5);
        assertEquals(4*0.5, strawbJam.getPrice(), 0.001);

    }

    @Test
    void testGetDaysMade() {
        assertEquals(0, strawbJam.getDaysMade());
        strawbJam.setDaysMade(1);
        assertEquals(1, strawbJam.getDaysMade());
    }

    @Test
    void testSetDaysMade() {
        assertEquals(0, strawbJam.getDaysMade());
        strawbJam.setDaysMade(1);
        assertEquals(1, strawbJam.getDaysMade());
        strawbJam.setDaysMade(60);
        assertEquals(60, strawbJam.getDaysMade());
    }

    @Test 
    void testGetSugar() {
        assertEquals(0, strawBlueGraJam.getSugar(), 0.001);
        assertEquals(50, strawbJam.getSugar(), 0.001);
        assertEquals(75, strawBluebJam.getSugar(), 0.001);
    }

    @Test
    void testSetSugar() {
        assertEquals(0, strawBlueGraJam.getSugar(), 0.001);
        strawBlueGraJam.setSugar(0);
        assertEquals(0, strawBlueGraJam.getSugar(), 0.001);

        strawBlueGraJam.setSugar(100);
        assertEquals(100, strawBlueGraJam.getSugar(), 0.001);
    }

    @Test
    void testGetPromotion() {
        assertEquals(1, strawbJam.getPromotion(), 0.001);
        strawbJam.setPromotion(0.5);
        assertEquals(0.5, strawbJam.getPromotion(), 0.001);
        strawbJam.setPromotion(1);
        assertEquals(1, strawbJam.getPromotion(), 0.001);
    }

    @Test
    void testSetPromotion() {
        assertEquals(1, strawbJam.getPromotion(), 0.001);
        strawbJam.setPromotion(1);
        assertEquals(1, strawbJam.getPromotion(), 0.001);
        assertEquals(4, strawbJam.getPrice(), 0.001);

        strawbJam.setPromotion(1);
        assertEquals(4, strawbJam.getPrice(), 0.001);
        assertEquals(1, strawbJam.getPromotion(), 0.001);

        strawbJam.setPromotion(0.5);
        assertEquals(0.5, strawbJam.getPromotion(), 0.001);
        assertEquals(4*0.5, strawbJam.getPrice(), 0.001);

        strawbJam.setPromotion(1);
        assertEquals(4, strawbJam.getPrice(), 0.001);
        assertEquals(1, strawbJam.getPromotion(), 0.001);
    }
}
