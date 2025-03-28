package model;

import java.util.ArrayList;
import java.util.Random;

import org.json.JSONObject;

import exceptions.NoMoney;
import persistence.Writable;

// a class which handles all of JamGameApp's background computations
public class JamGame implements Writable {
    private GameState gameState;
    private Inventory inventory;
    private int name;

    // EFFECTS: constructor for JamGame
    public JamGame(GameState gameState, Inventory inventory) {
        this.gameState = gameState;
        this.inventory = inventory;
    }

    // EFFECTS: returns the gameState
    public GameState getGameState() {
        return gameState;
    }


    // MODIFIES: this
    // EFFECTS: sets the gameState
    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }


    // EFFECTS: returns the inventory
    public Inventory getInv() {
        return inventory;
    }


    // MODIFIES: this
    // EFFECTS: sets the gameState
    public void setInv(Inventory inventory) {
        this.inventory = inventory;
    }

    // MODIFIES: this
    // EFFECTS: sets the save file name of the current jamGame
    public void setSaveName(int name) {
        this.name = name;
    }

    // EFFECTS: returns the name of the current save file
    public int getSaveName() {
        return name;
    }

    // EFFECTS: takes in the name of a fruit and returns the amount of the named fruit owned
    public int fruitAmount(String name) {
        ArrayList<Fruit> fruitInv = inventory.getFruitInventory();

        for (int x = 0; x < fruitInv.size(); x++) {
            if (fruitInv.get(x).getName().equals(name)) {
                return fruitInv.get(x).getQuantity();
            }
        }
        return 0;
    }

    // EFFECTS: returns the amount of crops that are planted and need to be watered
    public int getCropsNeedWatering() {
        int counter = 0;

        for (Fruit current : inventory.getCrops()) {
            if (!current.getWateredStatus() && current.getGrowingStatus()) {
                counter++;
            }
        }
        return counter;
    }

    // EFFECTS: returns the number of crops that are planted and can be harvested
    public int getCropsHarvestable() {
        int counter = 0;

        for (Fruit current : inventory.getCrops()) {
            if (!current.getGrowingStatus()) {
                counter++;
            }
        }
        return counter;
    }

    // MODIFIES: this
    // EFFECTS: water growing crops
    public void water() {
        for (Fruit current : inventory.getCrops()) {
            if (!current.getWateredStatus()) {
                current.setWateredStatus(true);
            }
        }

        EventLog.getInstance().logEvent(new Event("Watered crops"));
    }

    // MODIFIES: this
    // EFFECTS: harvest all plants that can be harvested
    public void harvestCrops() {
        ArrayList<Fruit> removeCrops = new ArrayList<>();
        ArrayList<Fruit> crops = inventory.getCrops();
        ArrayList<Fruit> fruitInv = inventory.getFruitInventory();

        for (Fruit current : crops) {
            if (!current.getGrowingStatus()) {
                for (int x = 0; x < inventory.getFruitInventory().size(); x++) {
                    // if the current crop name = fruit at index x then ++fruit(x)
                    if (fruitInv.get(x).getName().equals(current.getName())) {
                        fruitInv.get(x).setQuantity(fruitAmount(current.getName()) + 1);
                        removeCrops.add(current);
                    }
                }
            }
        }

        for (int x = 0; x < removeCrops.size(); x++) {
            crops.remove(removeCrops.get(x));
        }

        EventLog.getInstance().logEvent(new Event("Crops were harvested"));
    }

    // MODIFIES: this
    // EFFECTS: adds money from selling jam and adds jam to sold and removes from inventory
    public void sell(Jam soldJam) {
        // money += soldJam
        inventory.setMoney(inventory.getMoney() + soldJam.getPrice());
        // totalMoney += soldJam
        gameState.setTotalMoney(gameState.getTotalMoney() + soldJam.getPrice());
        gameState.getSold().add(soldJam);
        inventory.getJamInventory().remove(soldJam);

        EventLog.getInstance().logEvent(new Event("Sold jam"));
    }

    // MODIFIES: this
    // EFFECTS: checks if user has enough funds and subtracts the money spent from buying seeds
    //          and then adds the purchased seeds to crops
    public void spendMoney(int input) throws NoMoney {
        if (input == 1 && inventory.getMoney() >= 2) {
            inventory.getCrops().add(new Fruit("Strawberry"));
            inventory.setMoney(inventory.getMoney() - 2);
            EventLog.getInstance().logEvent(new Event("Strawberry seeds added to crops"));
        } else if (input == 2 && inventory.getMoney() >= 1) {
            inventory.getCrops().add(new Fruit("Blueberry"));
            inventory.setMoney(inventory.getMoney() - 1);
            EventLog.getInstance().logEvent(new Event("Blueberry seeds added to crops"));
        } else if (input == 3 && inventory.getMoney() >= 1.2) {
            inventory.getCrops().add(new Fruit("Grape"));
            inventory.setMoney(inventory.getMoney() - 1.2);
            EventLog.getInstance().logEvent(new Event("Grape seeds added to crops"));
        } else if (input == 4 && inventory.getMoney() >= 4.5) {
            inventory.getCrops().add(new Fruit("Peach"));
            inventory.setMoney(inventory.getMoney() - 4.5);
            EventLog.getInstance().logEvent(new Event("Peach seeds added to crops"));
        } else {
            throw new NoMoney();
        }
    }

    // MODIFIES: this
    // EFFECTS: if a jam has the promotional fruit updates its price by the promo rate
    public void updateJamPrices() {
        for (Jam current : inventory.getJamInventory()) {
            for (int x = 0; x < current.getFlavours().size(); x++) {
                if (current.getFlavours().get(x).getName().equals(gameState.getPromoFruit())) {
                    // i am so sorry for this disgusting if statement ;_;
                    current.setPromotion(gameState.getPromoRate());
                    current.setPrice(current.getPrice() * current.getPromotion());
                }
            }
        }
    }

    // EFFECTS: generates the daily promotional fruit
    public String generateDailyPromo() {
        int range = (3 - 0) + 1;
        int value = (int)(Math.random() * range) + 0;

        ArrayList<String> randomFruit = new ArrayList<>();
        randomFruit.add("Strawberry");
        randomFruit.add("Blueberry");
        randomFruit.add("Grape");
        randomFruit.add("Peach");

        return randomFruit.get(value);
    }

    // MODIFIES: this
    // EFFECTS: checks if the quota has been met at the end of the week
    //          otherwise throws NoMoney exception
    public void metQuota() throws NoMoney {
        if (gameState.getDays() == 7 && gameState.getQuota() > 0) {
            throw new NoMoney();
        } else if (gameState.getDays() == 1) {
            gameState.setQuota((gameState.getWeeks() + 1) * 5);
        }
    }

    // MODIFIES: this
    // EFFECTS: moves the date +1, if it reaches the end of the week reset
    public void updateDate() {
        gameState.setWeeks(gameState.getWeeks() + gameState.getDays() / 7);
        gameState.setDays(gameState.getDays() % 7 + 1);
    }

    // MODIFIES: this
    // EFFECTS: resets water status and grows all watered crops
    public void updateCrops() {
        for (Fruit current : inventory.getCrops()) {
            if (current.getWateredStatus()) {
                current.setDaysGrown(current.getDaysGrown() + 1);
            }
            current.setWateredStatus(false);
            if (current.getDaysGrown() >= current.getGrowTime()) {
                current.setGrowingStatus(false);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: resets and sets the daily promotional fruit and rates
    public void setDailyPromo() {
        for (Jam current : inventory.getJamInventory()) {
            current.setPromotion(1);
        }

        gameState.setPromoFruit(generateDailyPromo());
        gameState.setPromoRate(Math.floor((new Random().nextDouble() + 1) * 100) / 100);
    }

    // MODIFIES: this
    // EFFECTS: checks if user has enough money to pay their bills and pays it
    public void payBills() throws NoMoney {
        if (inventory.getMoney() >= gameState.getQuota()) {
            inventory.setMoney(inventory.getMoney() - gameState.getQuota());
            gameState.setQuota(0);
        } else {
            throw new NoMoney();
        }
    }

    // EFFECTS: implementing writable method
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("save name", name);
        json.put("game state", gameState.toJson());
        json.put("inv", inventory.toJson());
        return json;
    }

}
