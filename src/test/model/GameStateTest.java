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
        assertEquals(new Fruit("Strawberry"), test.getPromoFruit());
        assertEquals(1, test.getPromoRate(), 0.0001);
        assertEquals(5, test.getQuota(), 0.0001);
        assertEquals(new ArrayList<>(), test.getSold());
        assertEquals(0, test.getTotalMoney(), 0.0001);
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
        assertEquals(new Fruit("Strawberry"), test.getPromoFruit());
        // default promo fruit starts as a strawberry, gets changed as soon as
        // program is run
    }

    @Test
    void testSetPromoFruit() {
        assertEquals(new Fruit("Strawberry"), test.getPromoFruit());
        test.setPromoFruit(new Fruit("Strawberry"));
        assertEquals(new Fruit("Strawberry"), test.getPromoFruit());
        test.setPromoFruit(new Fruit("Blueberry"));
        assertEquals(new Fruit("Blueberry"), test.getPromoFruit());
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
        assertEquals(null, test.getSold());
    }

    @Test
    void testSetSold() {
        assertEquals(null, test.getSold());
        test.setSold(null);
        assertEquals(null, test.getSold());

        ArrayList<Jam> temp = new ArrayList<>();
        temp.add(new Jam(new Fruit("Strawberry")));

        test.setSold(temp);
        assertEquals(temp, test.getSold());
    }
}
