package model;

import java.util.ArrayList;

// creates the properties of the jam objects
public class Jam {

    private ArrayList<Fruit> flavours;
    private double price;
    private int daysMade;
    private double sugar;    
    private boolean promotion;

    // EFFECTS: constructor for one fruit added
    public Jam(Fruit fruit1) {
        //stub
    } 

    // REQUIRES: !fruit1.equals(fruit2) 
    // EFFECTS: constructor for two different fruits added
    public Jam(Fruit fruit1, Fruit fruit2) {
        //stub
    } 

    // REQUIRES: !fruit1.equals(fruit2), !fruit1.equals(fruit3), !fruit2.equals(fruit3)
    // EFFECTS: constructor for three different fruits added
    public Jam(Fruit fruit1, Fruit fruit2, Fruit fruit3) {
        //stub
    } 
   
    // REQUIRES: the jam has at least one flavour
    // EFFECTS: returns the list of fruit flavours in this jam
    public ArrayList<Fruit> getFlavours() {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the list of fruit flavours for this jam
    public void setFlavours(ArrayList<Fruit> flavours) {
        //stub
    }

    // EFFECTS: returns the daily price of this jam on the current day
    public double getPrice() {
        return 0; //stub
    }

    // REQUIRES: price >= 0
    // MODIFIES: this
    // EFFECTS: sets the price of this jam
    public void setPrice(double price) {
        //stub
    }

    // EFFECTS: returns the number of days this jam has been in storage
    public int getDaysMade() {
        return 0; //stub
    }

    // REQUIRES: daysMade >= 0
    // MODIFIES: this
    // EFFECTS: sets the number of days this jam has been in storage
    public void setDaysMade(int daysMade) {
        //stub
    }

    // EFFECTS: returns the percent of sugar added to this jam
    public double getSugar() {
        return 0; //stub
    }

    // REQUIRES: sugar >= 0
    // MODIFIES: this
    // EFFECTS: sets the percent of sugar added to this jam
    public void setSugar(double sugar) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: returns true and calls promotionPrice() if there is a 
    //          promotion for this jam type, else returns false and does nothing
    public boolean getPromotion() {
        return false; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the value of promotion to be true or false and calls
    //          promotionPrice() accordingly
    public void setPromotion(boolean promotion) {
        //stub
    }

    // REQUIRES: currentPrice >= 0, 2 >= promo >= 0
    // MODIFIES: this
    // EFFECTS: changes the currentPrice according to the demand
    public void promotionPrice(double currentPrice, double promo) {
        //stub
    }

}