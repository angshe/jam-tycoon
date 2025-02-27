package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class GameStateTest {
    GameState test;

    @BeforeEach
    void setup(){
        test = new GameState();
    }

    @Test
    void testGameState() {
        assertEquals(1, test.getDays());
        assertEquals(1, test.getWeeks());
        assertEquals(null, test.getPromoFruit());
        assertEquals(1, test.getPromoRate(), 0.0001);
        assertEquals(5, test.getQuota(), 0.0001);
        assertEquals(new ArrayList<>(), test.getSold());
        assertEquals(5, test.getTotalMoney(), 0.0001);
    }

    @Test
    void testGetDays() {
        assertEquals(1, test.getDays());
    }

    @Test
    void testSetDays() {
        assertEquals(1, test.getDays());
        test.setDays(1);
        assertEquals(1, test.getDays());
        test.setDays(5);
        assertEquals(5, test.getDays());
    }

    @Test
    void testGetWeeks() {
        assertEquals(1, test.getWeeks());
    }

    @Test
    void testSetWeeks() {
        assertEquals(1, test.getWeeks());
        test.setWeeks(1);
        assertEquals(1, test.getWeeks());
        test.setWeeks(5);
        assertEquals(5, test.getWeeks());
    }

    @Test
    void testGetPromoFruit() {
        assertEquals(null, test.getPromoFruit());
    }

    @Test
    void testSetPromoFruit() {
        assertEquals(null, test.getPromoFruit());
        test.setPromoFruit(null);
        assertEquals(null, test.getPromoFruit());
        Fruit fruit = new Fruit("Blueberry");
        test.setPromoFruit(fruit);
        assertEquals(fruit, test.getPromoFruit());
    }

    @Test
    void testGetPromoRate() {
        assertEquals(1, test.getPromoRate(), 0.0001);
    }

    @Test
    void testSetPromoRate() {
        assertEquals(1, test.getPromoRate(), 0.0001);
        test.setPromoRate(1);
        assertEquals(1, test.getPromoRate(), 0.0001);
        test.setPromoRate(5);
        assertEquals(5, test.getPromoRate(), 0.0001);
    }

    @Test
    void testGetQuota() {
        assertEquals(5, test.getQuota(), 0.0001);
    }

    @Test
    void testSetQuota() {
        assertEquals(5, test.getQuota(), 0.0001);
        test.setQuota(5);
        assertEquals(5, test.getQuota(), 0.0001);
        test.setQuota(10);
        assertEquals(10, test.getQuota(), 0.0001);
    }
   
    @Test
    void testGetTotalMoney() {
        assertEquals(5, test.getTotalMoney(), 0.0001);
    }

    @Test
    void testSetTotalMoney() {
        assertEquals(5, test.getTotalMoney(), 0.0001);
        test.setTotalMoney(5);
        assertEquals(5, test.getTotalMoney(), 0.0001);
        test.setTotalMoney(10);
        assertEquals(10, test.getTotalMoney(), 0.0001);
    }

    @Test
    void testGetSold() {
        assertEquals(new ArrayList<>(), test.getSold());
    }

    @Test
    void testSetSold() {
        assertEquals(new ArrayList<>(), test.getSold());
        test.setSold(new ArrayList<>());
        assertEquals(new ArrayList<>(), test.getSold());

        ArrayList<Jam> temp = new ArrayList<>();
        temp.add(new Jam(new Fruit("Strawberry")));

        test.setSold(temp);
        assertEquals(temp, test.getSold());
    }
}
