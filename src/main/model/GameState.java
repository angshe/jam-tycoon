package model;

import java.util.ArrayList;

// a class which holds the values set for each day
public class GameState {
    private int days; 
    private int weeks; 
    private Fruit promoFruit; 
    private double promoRate;
    private double quota;
    private double totalMoney;
    private ArrayList<Jam> sold;

    // EFFECTS: constructs the current state of the game
    public GameState() {
        //stub
    }

    // EFFECTS: returns the current day
    public int getDays() {
        return 0; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the current day
    public void setDays(int days) {
        //stub
    }

    // EFFECTS: returns the current week
    public int getWeeks() {
        return 0; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the current week
    public void setWeeks(int weeks) {
        //stub
    }

    // EFFECTS: returns the current fruit that has a promotion
    public Fruit getPromoFruit() {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the current fruit that has a promotion
    public void setPromoFruit(Fruit promoFruit) {
        //stub
    }

    // EFFECTS: returns the daily promo rate for the promo fruit
    public double getPromoRate() {
        return 0; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the daily rate for the promo fruit
    public void setPromoRate(double promoRate) {
        //stub
    }

    // EFFECTS: returns the weekly quote
    public double getQuota() {
        return 0; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the weekly quota
    public void setQuota(double quota) {
        //stub
    }

    // EFFECTS: returns the total money the user has made
    public double getTotalMoney() {
        return 0; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the total money the user has made
    public void setTotalMoney(double totalMoney) {
        //stub
    }

    // EFFECTS:
    public ArrayList<Jam> getSold() {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the jam sold
    public void setSold() {
        //stub
    }
}
