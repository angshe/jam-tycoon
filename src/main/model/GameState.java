package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// a class which holds the values set for each day
public class GameState implements Writable {
    private int days; 
    private int weeks; 
    private Fruit promoFruit; 
    private double promoRate;
    private double quota;
    private double totalMoney;
    private ArrayList<Jam> sold;

    // EFFECTS: constructs the current state of the game
    public GameState() {
        days = 1;
        weeks = 1;
        promoRate = 1;
        quota = 5;
        totalMoney = 5;
        sold = new ArrayList<>();
    }

    // EFFECTS: returns the current day
    public int getDays() {
        return days;
    }

    // MODIFIES: this
    // EFFECTS: sets the current day
    public void setDays(int days) {
        this.days = days;
    }

    // EFFECTS: returns the current week
    public int getWeeks() {
        return weeks;
    }

    // MODIFIES: this
    // EFFECTS: sets the current week
    public void setWeeks(int weeks) {
        this.weeks = weeks;
    }

    // EFFECTS: returns the current fruit that has a promotion
    public Fruit getPromoFruit() {
        return promoFruit;
    }

    // MODIFIES: this
    // EFFECTS: sets the current fruit that has a promotion
    public void setPromoFruit(Fruit promoFruit) {
        this.promoFruit = promoFruit;
    }

    // EFFECTS: returns the daily promo rate for the promo fruit
    public double getPromoRate() {
        return promoRate;
    }

    // MODIFIES: this
    // EFFECTS: sets the daily rate for the promo fruit
    public void setPromoRate(double promoRate) {
        this.promoRate = promoRate;
    }

    // EFFECTS: returns the weekly quote
    public double getQuota() {
        return quota;
    }

    // MODIFIES: this
    // EFFECTS: sets the weekly quota
    public void setQuota(double quota) {
        this.quota = quota;
    }

    // EFFECTS: returns the total money the user has made
    public double getTotalMoney() {
        return totalMoney;
    }

    // MODIFIES: this
    // EFFECTS: sets the total money the user has made
    public void setTotalMoney(double totalMoney) {
        this.totalMoney = totalMoney;
    }

    // EFFECTS:
    public ArrayList<Jam> getSold() {
        return sold;
    }

    // MODIFIES: this
    // EFFECTS: sets the jam sold
    public void setSold(ArrayList<Jam> sold) {
        this.sold = sold;
    }

    // EFFECTS: implementing writable method
    @Override
    public JSONObject toJson() {
        return null; //stub
    }

    // EFFECTS: returns list of sold items as a JSON array
    private JSONArray soldToJson() {
        return null; //stub
    }
}
