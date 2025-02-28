
package model;

import org.json.JSONObject;

import persistence.Writable;

// creates the properties of the fruit objects
public class Fruit implements Writable {

    private boolean growingStatus; // if the plant can be harvested or not
    private boolean wateredStatus;
    private String name;
    private double value;
    private int growTime; // how many days it takes to finish growing
    private int daysGrown; // # of days it has been planted
    private int quantity;

    // EFFECTS: fruit constructor
    public Fruit(String name) {
        this.name = name;
        growingStatus = true;
        wateredStatus = false;
        daysGrown = 1;
        quantity = 0;

        // add try catch
        if (name.equals("Strawberry")) {
            value = 2;
            growTime = 3;
        } else if (name.equals("Blueberry")) {
            value = 1;
            growTime = 1;
        } else if (name.equals("Grape")) {
            value = 1.2;
            growTime = 2;
        } else {
            value = 4.5;
            growTime = 6;
        }
    }

    // EFFECTS: returns false if plant is ready to be harvested else true
    //          if it's still growing
    public boolean getGrowingStatus() {
        return growingStatus;
    }

    // MODIFIES: this
    // EFFECTS: uses growingStatus to set if the plant can be harvested (false)
    //          or if it's still growing (true)
    public void setGrowingStatus(boolean growingStatus) {
        this.growingStatus = growingStatus;
    }

    // EFFECTS: returns true if plant has been watered for the day else false
    public boolean getWateredStatus() {
        return wateredStatus;
    }

    // MODIFIES: this
    // EFFECTS: sets the status of the plant if they have been watered for the day
    public void setWateredStatus(boolean wateredStatus) {
        this.wateredStatus = wateredStatus;
    }

    // EFFECTS: returns the name of the fruit
    public String getName() {
        return name;
    }

    // MODIFIES: this
    // EFFECTS: sets the name of the fruit
    public void setName(String name) {
        this.name = name;
    }

    // EFFECTS: returns the value of the fruit
    public double getValue() {
        return value;
    }

    // MODIFIES: this
    // EFFECTS: sets the value of the fruit
    public void setValue(double value) {
        this.value = value;
    }

    // EFFECTS: returns the total days needed for the plant to mature
    public int getGrowTime() {
        return growTime;
    }

    // MODIFIES: this
    // EFFECTS: sets the total days needed for the plant to mature
    public void setGrowTime(int growTIme) {
        this.growTime = growTIme;
    }

    // EFFECTS: returns the days it has been planted
    public int getDaysGrown() {
        return daysGrown;
    }

    // MODIFIES: this
    // EFFECTS: sets the days it has been planted
    public void setDaysGrown(int daysGrown) {
        this.daysGrown = daysGrown;
    }

    // EFFECTS: returns the amount of this fruit the user owns
    public int getQuantity() {
        return quantity; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the quantity of this fruit
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // EFFECTS: implementing writable method
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("grow status", growingStatus);
        json.put("watered status", wateredStatus);
        json.put("name", name);
        json.put("value", value);
        json.put("grow time", growTime);
        json.put("days grown", daysGrown);
        json.put("quantity", quantity);
        return json;
    }
}