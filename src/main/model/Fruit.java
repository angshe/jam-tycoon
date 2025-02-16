
package model;

// creates the properties of the fruit objects
public class Fruit {

    private boolean growingStatus; // if the plant can be harvested or not
    private boolean wateredStatus;
    private String name;
    private double value;
    private int growTime; // how many days it takes to finish growing
    private int daysGrown; // # of days it has been planted

    // EFFECTS: fruit constructor
    public Fruit(String name) {
        //stub
    }

    // EFFECTS: returns false if plant is ready to be harvested else true
    //          if it's still growing
    public boolean getGrowingStatus() {
        return false; //stub
    }

    // MODIFIES: this
    // EFFECTS: uses growingStatus to set if the plant can be harvested (false)
    //          or if it's still growing (true)
    public void setGrowingStatus(boolean growingStatus) {
        //stub
    }

    // EFFECTS: returns true if plant has been watered for the day else false
    public boolean getWateredStatus() {
        return false; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the status of the plant if they have been watered for the day
    public void setWateredStatus(boolean wateredStatus) {
        //stub
    }

    // EFFECTS: returns the name of the fruit
    public String getName() {
        return ""; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the name of the fruit
    public void setName(String name) {
        //stub
    }

    // EFFECTS: returns the value of the fruit
    public double getValue() {
        return 0.1; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the value of the fruit
    public void setValue(double value) {
        //stub
    }

    // EFFECTS: returns the total days needed for the plant to mature
    public int getGrowTime() {
        return -1; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the total days needed for the plant to mature
    public void setGrowTime(int growTIme) {
        //stub
    }

    // EFFECTS: returns the days it has been planted
    public int getDaysGrown() {
        return -1; //stub
    }

    // MODIFIES: this
    // EFFECTS: sets the days it has been planted
    public void setDaysGrown(int daysGrown) {
        //stub
    }
}
