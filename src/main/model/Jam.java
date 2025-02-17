package model;

import java.util.ArrayList;

// creates the properties of the jam objects
public class Jam {

    private ArrayList<Fruit> flavours;
    private double price;
    private double defaultPrice;
    private int daysMade;
    private int sugar;    
    private double promotion;

    // EFFECTS: constructor for one fruit added and the sugar level
    public Jam(Fruit fruit1, int sugar) {
        flavours = new ArrayList<>();
        flavours.add(fruit1);
        this.sugar = sugar;
        price = fruit1.getValue()*2;
        defaultPrice = price;
        daysMade = 0;
        promotion = 1;
    } 

    // REQUIRES: !fruit1.equals(fruit2) 
    // EFFECTS: constructor for two different fruits added and the sugar level
    public Jam(Fruit fruit1, Fruit fruit2, int sugar) {
        flavours = new ArrayList<>();
        flavours.add(fruit1);
        flavours.add(fruit2);
        this.sugar = sugar;
        price = (fruit1.getValue()*2 + fruit2.getValue()*1.5)*.8;
        defaultPrice = price;
        daysMade = 0;
        promotion = 1;
    } 

    // REQUIRES: !fruit1.equals(fruit2), !fruit1.equals(fruit3), !fruit2.equals(fruit3)
    // EFFECTS: constructor for three different fruits added and the sugar level
    public Jam(Fruit fruit1, Fruit fruit2, Fruit fruit3, int sugar) {
        flavours = new ArrayList<>();
        flavours.add(fruit1);
        flavours.add(fruit2);
        flavours.add(fruit3);
        this.sugar = sugar;
        price = (fruit1.getValue()*2 + fruit2.getValue()*1.5 + fruit3.getValue())*.5;
        defaultPrice = price;
        daysMade = 0;
        promotion = 1;
    } 
   
    // REQUIRES: the jam has at least one flavour
    // EFFECTS: returns the list of fruit flavours in this jam
    public ArrayList<Fruit> getFlavours() {
        return flavours; 
    }

    // MODIFIES: this
    // EFFECTS: sets the list of fruit flavours for this jam
    public void setFlavours(ArrayList<Fruit> flavours) {
        this.flavours = flavours;
    }

    // MODIFIES: this
    // EFFECTS: adds a flavour to the current list of fruit flavours
    //          if the flavour is already in the list don't add it again
    public void addFlavours(Fruit flavour) {
        if (!flavours.contains(flavour)) {
            flavours.add(flavour);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a flavour from the current list of fruit flavours
    //          if there is only one flavour don't remove it
    public void removeFlavours(Fruit flavour) {
        if (flavours.size() != 1) {
            if (flavours.contains(flavour)) {
                flavours.remove(flavour);
            }
        }

    }

    // EFFECTS: returns the daily price of this jam on the current day
    public double getPrice() {
        double daysMadePrice = price * (1 - 0.1*(daysMade/7));

        if (getPromotion() != 1) {
            price = Math.floor(daysMadePrice * 100) / 100;
            price = price * promotion;

        } else {
            price = Math.floor(daysMadePrice * 100) / 100;
        }
        
        return price;
    }

    // REQUIRES: price >= 0
    // MODIFIES: this
    // EFFECTS: sets the price of this jam
    public void setPrice(double price) {
        this.price = price;
    }

    // EFFECTS: returns the number of days this jam has been in storage
    public int getDaysMade() {
        return daysMade;
    }

    // REQUIRES: daysMade >= 0
    // MODIFIES: this
    // EFFECTS: sets the number of days this jam has been in storage
    public void setDaysMade(int daysMade) {
        this.daysMade = daysMade;
    }

    // EFFECTS: returns the percent of sugar added to this jam
    public double getSugar() {
        return sugar; //stub
    }

    // REQUIRES: sugar >= 0
    // MODIFIES: this
    // EFFECTS: sets the percent of sugar added to this jam
    public void setSugar(int sugar) {
        this.sugar = sugar;
    }

    // MODIFIES: this
    // EFFECTS: returns the percentage promo
    public double getPromotion() {
        return promotion; 
    }

    // MODIFIES: this
    // EFFECTS: sets the value of promotion to the % promo
    public void setPromotion(double promotion) {
        this.promotion = promotion;

        if (promotion == 1) {
            price = defaultPrice;
        }
    }

    // EFFECTS: returns the amount of this fruit the user owns
    public int getQuantity() {
        return 0; //stub
    }

}