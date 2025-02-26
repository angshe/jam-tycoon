package ui;

import model.Fruit;
import model.Jam;
import exceptions.*;

import java.util.Scanner;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;

// a game where you make and sell jam
public class JamGame {
    private int days;
    private int weeks;

    private Scanner scanner;
    private boolean isRunning;

    private ArrayList<Jam> cellarStorage;
    private ArrayList<Jam> jamInventory;
    private ArrayList<Fruit> fruitInventory;
    private ArrayList<Fruit> crops;
    private ArrayList<Jam> recipes;
    private ArrayList<Jam> sold;

    private double money;
    private double quota;
    private double totalMoney;
    private boolean promoChecked;

    private Fruit promoFruit;
    private double promoRate;

    // EFFECTS: creates the JamGame object in the console + introduction
    public JamGame() {
        init();

        System.out.println("Welcome to Jam Simulator!     Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Make and sell jam to meet your weekly quota! \n");
        System.out.println("You've received $5 to start ^_^ \n \n");
        System.out.println("Press any button to continue.");

        String press = scanner.nextLine();

        clear();

        while (isRunning) {
            try {
                handleMenu();
            } catch (InputMismatchException e) {
                scanner.next();
                System.out.println("Please type a number!");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Please type the proper number!");
            } catch (NotOption e) {
                System.out.println("Please choose a valid option.");
            }
        }

        gameOver();
    }

    // MODIFIES: this
    // EFFECTS: initializes the application
    public void init() {
        scanner = new Scanner(System.in);
        days = 1;
        weeks = 1;
        isRunning = true;

        cellarStorage = new ArrayList<>();
        jamInventory = new ArrayList<>();
        fruitInventory = new ArrayList<>();
        recipes = new ArrayList<>();
        crops = new ArrayList<>();

        money = 5;
        quota = 7;
        totalMoney = 5; 
        sold = new ArrayList<>();

        fruitInventory.add(new Fruit("Strawberry"));
        fruitInventory.add(new Fruit("Blueberry"));
        fruitInventory.add(new Fruit("Grape"));
        fruitInventory.add(new Fruit("Peach"));

        promoFruit = generateDailyPromo();
        promoRate = generatePromoRate();
    }

    // EFFECTS: displays the main menu's commands
    public void menu() {
        System.out.println("Jam Simulator                Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select where you would like to go.");
        System.out.println("");
        System.out.println("1. Jam Cellar - check your inventory");
        System.out.println("2. Kitchen    - make some jam!");
        System.out.println("3. Greenhouse - check on your crops");
        System.out.println("4. Store      - sell and buy");
        System.out.println("5. Bedroom    - honkshoomimimi");
        System.out.println("0. Exit");
    }

    // EFFECTS: handles the user inputs in the main menu
    public void handleMenu() throws InputMismatchException, NotOption {
        menu();

        int input = scanner.nextInt();
        
        if (input == 1) {
            clear();
            cellar();
        } else if (input == 2) {
            clear();
            kitchen();
        } else if (input == 3) {
            clear();
            greenhouse();
        } else if (input == 4) {
            clear();
            store();
        } else if (input == 5) {
            clear();
            bedroom();
        } else if (input == 0) {
            clear();
            isRunning = false;
        } else {
            throw new NotOption();
        }
    }

    // MODIFIES: this
    // EFFECTS: retreive or store jam
    public void cellar() throws InputMismatchException, NotOption {
        System.out.println("Jam Cellar                   Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select what you would like to do.");
        System.out.println("1. Store jam");
        System.out.println("2. Retreive jam");
        System.out.println("3. Check inventory");
        System.out.println("0. Return to main menu");

        int input = scanner.nextInt();

        if (input == 1) {
            clear();
            storeJam();
        } else if (input == 2) {
            clear();
            retreiveJam();
        } else if (input == 3) {
            clear();
            inventory();
        } else if (input == 0) {
            clear();
        } else {
            throw new NotOption();
        }
    }

    // MODIFIES: this
    // EFFECTS: lets the user take jam from their inventory and store it in the cellar
    public void storeJam() throws InputMismatchException, IndexOutOfBoundsException, NotOption {
        System.out.println("Jam Cellar                   Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select the jam you'd like to store. \n");

        int counter = 1;
        for (Jam current : jamInventory) {
            System.out.println(counter + ". " + getStringFlavours(current));
            counter++;
        }
        
        System.out.println("0. Cancel");

        int input = scanner.nextInt();

        if (input <= counter && input > 0) {
            cellarStorage.add(jamInventory.get(input - 1));
            jamInventory.remove(jamInventory.get(input - 1));

            System.out.println("Jam has been stored!");
            System.out.println("Press any button to return to the cellar.");

            String input2 = scanner.nextLine();
            cellar();
        } else if (input != 0) {
            throw new NotOption();
        }
    }

    // MODIFIES: this
    // EFFECTS: lets the user take jam from the cellar and store it in their inventory
    public void retreiveJam() throws InputMismatchException, IndexOutOfBoundsException, NotOption {
        System.out.println("Jam Cellar                   Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select the jam you'd like to retreive. \n");

        int counter = 1;
        for (Jam current : cellarStorage) {
            System.out.println(counter + ". " + getStringFlavours(current));
            counter++;
        }

        System.out.println("0. Cancel");

        int input = scanner.nextInt();

        if (input <= counter && input > 0) {
            jamInventory.add(cellarStorage.get(input - 1));
            cellarStorage.remove(cellarStorage.get(input - 1));

            System.out.println("Jam has been retreived!");
            cellar();
        } else if (input != 0) {
            throw new NotOption();
        }
    }

    
    // EFFECTS: displays the user's current inventory of jam, fruit, and money
    public void inventory() throws InputMismatchException, NotOption {
        int input;
        
        do {
            System.out.println("1. See all of the jam in your inventory");
            System.out.println("2. See all of the crops in your inventory");
            System.out.println("0. Return to main menu");

            input = scanner.nextInt();

            if (input == 1) {
                jamInventory();
            } else if (input == 2) {
                fruitInventory();
            } else if (input != 0) {
                throw new NotOption();
            } 
        } while (input != 0);
    }

    // EFFECTS: displays the user's current inventory of jam
    public void jamInventory() throws InputMismatchException {
        int counter = 1;
        if (!jamInventory.isEmpty()) {
            counter = 1;
            for (Jam current : jamInventory) {
                System.out.println(counter + ". " + getStringFlavours(current));
                counter++;
            }
        } else {
            System.out.println("Empty");
        }
        System.out.println("");
    }

    // EFFECTS: displays the user's current inventory of fruit
    public void fruitInventory() throws InputMismatchException {
        System.out.println("1. Strawberries: " + fruitAmount("Strawberry"));
        System.out.println("2. Blueberries: " + fruitAmount("Blueberry"));
        System.out.println("3. Grapes: " + fruitAmount("Grape"));
        System.out.println("4. Peaches: " + fruitAmount("Peach") + "\n");
    }

    // EFFECTS: takes in the name of a fruit and returns the index of the named fruit in fruitInventory
    public int fruitAmount(String name) {
        for (int x = 0; x < fruitInventory.size(); x++) {
            if (fruitInventory.get(x).getName().equals(name)) {
                return fruitInventory.get(x).getQuantity();
            }
        }
        return 0;
    }

    // EFFECTS: takes a jam and returns a string of all of its flavours.
    public String getStringFlavours(Jam jam) {
        String flavours = "";

        if (jam.getFlavours().size() == 1) {
            flavours = jam.getFlavours().get(0).getName();
        } else {
            for (int x = 0; x < jam.getFlavours().size(); x++) {
                flavours = flavours + ", " + jam.getFlavours().get(x).getName();
            }
        }

        return flavours;
    }

    // MODIFIES: this
    // EFFECTS: make jam and store the recipe
    public void kitchen() throws InputMismatchException, NotOption {
        System.out.println("Kitchen                      Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select what you would like to do.");
        System.out.println("1. Make jam!");
        System.out.println("2. View recipes");
        System.out.println("3. Check inventory");
        System.out.println("0. Return to main menu");
        
        int input = scanner.nextInt();

        if (input == 1) {
            clear();
            makeJam();
        } else if (input == 2) {
            clear();
            viewRecipes();
        } else if (input == 3) {
            clear();
            inventory();
        } else if (input == 0) {
            clear();
        } else {
            throw new NotOption();
        }
    }

    // MODIFIES: this
    // EFFECTS: make Jam and store it in your cellar, inventory, or sell it
    public void makeJam() throws InputMismatchException, IndexOutOfBoundsException, NotOption {
        System.out.println("Kitchen                      Day " + days + ", Week " + weeks);
        System.out.println("===========================================");

        Jam jam;
        ArrayList<Fruit> currentFlavours = addFlavour(new ArrayList<>());
        if (currentFlavours.size() == 1) {
            jam = new Jam(currentFlavours.get(0));
        } else if (currentFlavours.size() == 2) {
            jam = new Jam(currentFlavours.get(0), currentFlavours.get(1));
        } else {
            jam = new Jam(currentFlavours.get(0), currentFlavours.get(1), currentFlavours.get(2));
        }
        storeJamChoice(jam);

        kitchen();
    }

    // MODIFIES: this
    // EFFECTS: adds a flavour to the jam and returns the list of flavours (up to 3) after recursion
    public ArrayList<Fruit> addFlavour(ArrayList<Fruit> flavours) throws InputMismatchException {
        int input = -1;
        do {
            if (flavours.size() < 3) {
                System.out.println("\nYou can have up to 3 flavours, please select the fruit you'd like to add! \n");
                fruitInventory();
            }
            if (flavours.size() > 0) {
                System.out.println("0. Finish making the jam");
            } else {
                System.out.println("0. Cancel");
            }
            
            input = scanner.nextInt();

            if (input <= 4 && input >= 1) {
                try {
                    flavours.add(selectedFlavour(input));
                } catch (NoFruit e) {
                    System.out.println("You don't have enough fruit! Please select something else.");
                }
            } else if (input != 0) {
                System.out.println("Please choose one of the provided options."); // not using NotOption so user doesn't lose current jam
            }
        } while (input != 0 && flavours.size() < 3);
        
        return flavours;
    }

    // EFFECTS: takes an input and returns the associated fruit
    public Fruit selectedFlavour(int input) throws NoFruit {
        String name = "";

        if (input == 1) {
            name = "Strawberry";
        } else if (input == 2) {
            name = "Blueberry";
        } else if (input == 3) {
            name = "Grape";
        } else {
            name = "Peach";
        }

        if (fruitAmount(name) == 0) {
            throw new NoFruit();
        } 
        
        fruitInventory.get(input - 1).setQuantity(fruitAmount(name) - 1);
        return new Fruit(name);
    }

    // MODIFIES: this
    // EFFECTS: choose where to store jam after it's been made
    public void storeJamChoice(Jam jam) throws InputMismatchException, NotOption {
        System.out.println("Where would you like to store your jam?");
        System.out.println("1. Store in cellar");
        System.out.println("2. Store in inventory \n");

        int input = scanner.nextInt();

        if (input == 1) {
            cellarStorage.add(jam);
        } else if (input == 2) {
            jamInventory.add(jam);
        } else if (input != 0) {
            throw new NotOption();
        }

        recipes(jam);
    }

    // MODIFIES: this
    // EFFECTS: stores the current jam into the recipe book
    public void recipes(Jam jam) throws InputMismatchException, NotOption {
        System.out.println("Would you like to record the recipe?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        int input = scanner.nextInt();
        if (input == 1) {
            recipes.add(jam);
        } else if (input != 2) {
            throw new NotOption();
        }
    }

    // EFFECTS: view the recipes stored
    public void viewRecipes() throws NotOption {
        int counter = 1;

        if (recipes.isEmpty()) {
            System.out.println("Empty");
        } else {
            for (Jam current : recipes) {
                System.out.println(counter + ". " + getStringFlavours(current) + " jam | Price: " + current.getPrice());
            }
        }
        System.out.println("0. Return to main menu");

        int input = scanner.nextInt();
        if (input == 0) {
            kitchen();
        } else {
            throw new NotOption();
        }
    }

    // MODIFIES: this
    // EFFECTS: plant and harvest crops
    public void greenhouse() throws InputMismatchException, NotOption {
        int cropsNeedWatering = getCropsNeedWatering();
        int cropsHarvestable = getCropsHarvestable();

        System.out.println("Greenhouse                   Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select what you would like to do.");
        System.out.println("1. Water crops    - " + cropsNeedWatering + " crops need watering");
        System.out.println("2. Harvest plants - " + cropsHarvestable + " crops can be harvested");
        System.out.println("0. Return to main menu");
        
        int input = scanner.nextInt();

        if (input == 1) {
            clear();
            tendCrops();
        } else if (input == 2) {
            clear();
            harvest();
        } else if (input == 0) {
            clear();
        } else {
            throw new NotOption();
        }
    }

    // EFFECTS: returns the amount of crops that are planted and need to be watered
    public int getCropsNeedWatering() {
        int counter = 0;
        for (Fruit current : crops) {
            if (!current.getWateredStatus() && current.getGrowingStatus()) {
                counter++;
            }
        }
        return counter;
    }

    // EFFECTS: returns the number of crops that are planted and can be harvested
    public int getCropsHarvestable() {
        int counter = 0;
        for (Fruit current : crops) {
            if (!current.getGrowingStatus()) {
                counter++;
            }
        }
        return counter;
    }

    // MODIFIES: this
    // EFFECTS: water growing crops and harvest any fully grown crops
    public void tendCrops() throws InputMismatchException, NotOption {
        for (Fruit current : crops) {
            if (!current.getWateredStatus()) {
                current.setWateredStatus(true);
            }
        }
        System.out.println("All crops were watered!");
        greenhouse();
    }

    // MODIFIES: this
    // EFFECTS: harvest all plants that can be harvested
    public void harvest() throws InputMismatchException, NotOption {
        ArrayList<Fruit> remove = new ArrayList<>();
        for (Fruit current : crops) {
            if (!current.getGrowingStatus()) {
                for (int x = 0; x < fruitInventory.size(); x++) {
                    if (fruitInventory.get(x).getName().equals(current.getName())) {
                        fruitInventory.get(x).setQuantity(fruitAmount(current.getName()) + 1);
                        remove.add(current);
                    }
                }
            }
        }

        for (int x = 0; x < remove.size(); x++) {
            crops.remove(remove.get(x));
        }

        System.out.println("All crops were harvested!");
        greenhouse();
    }

    // MODIFIES: this
    // EFFECTS: sell jam or buy crops
    public void store() throws InputMismatchException, NotOption {
        System.out.println("Store                        Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select what you would like to do.");
        System.out.println("1. Sell jam");
        System.out.println("2. Buy seeds");
        System.out.println("3. Check promotions");
        System.out.println("0. Return to main menu");
        
        int input = scanner.nextInt();

        if (input == 1) {
            clear();
            sellJam();
        } else if (input == 2) {
            clear();
            buySeeds();
        } else if (input == 3) {
            clear();
            checkPromo(promoChecked);
        } else if (input == 0) {
            clear();
        } else {
            throw new NotOption();
        }
    }

    // MODIFIES: this
    // EFFECTS: select a Jam from your inventory and sell it
    public void sellJam() throws InputMismatchException, IndexOutOfBoundsException, NotOption {
        System.out.println("Select a jam to sell.");

        int counter = 1;
        for (Jam current : jamInventory) {
            System.out.println(counter + ". " + getStringFlavours(current));
            counter++;
        }
        System.out.println("0. Cancel");

        int input = scanner.nextInt();

        if (input <= jamInventory.size() && input > 0) {
            Jam soldJam = jamInventory.get(input - 1);
            money = money + soldJam.getPrice();
            totalMoney = totalMoney + soldJam.getPrice();
            sold.add(soldJam);
            jamInventory.remove(soldJam);
            System.out.println("Sold!");
        } else if (input != 0) {
            throw new NotOption();
        }
        store();
        
    }

    // MODIFIES: this
    // EFFECTS: select a seed to buy if you have enough money
    public void buySeeds() throws InputMismatchException, NotOption {
        System.out.println("You have $" + money);
        System.out.println("1. ($2.00) Strawberry seeds - 3 days");
        System.out.println("2. ($1.00) Blueberry seeds  - 1 day");
        System.out.println("3. ($1.20) Grape seeds      - 2 days");
        System.out.println("4. ($4.50) Peach seeds      - 6 days");
        System.out.println("0. Cancel");

        int input = scanner.nextInt();

        if (input <= 4 && input > 0) {
            spendMoney(input);
        } else if (input != 0) {
            throw new NotOption();
        }
        store();
    }

    // MODIFIES: this
    // EFFECTS: subtracts the money spent from buying seeds
    public void spendMoney(int input) throws InputMismatchException {
        if (input == 1 && money >= 2) {
            crops.add(new Fruit("Strawberry"));
            money -= 2;
        } else if (input == 2 && money >= 1) {
            crops.add(new Fruit("Blueberry"));
            money -= 1;
        } else if (input == 3 && money >= 1.2) {
            crops.add(new Fruit("Grape"));
            money -= 1.2;
        } else if (input == 4 && money >= 4.5) {
            crops.add(new Fruit("Peach"));
            money -= 4.5;
        } else {
            System.out.println("You don't have enough money!");
        }
    }

    // EFFECTS: check the most popular jam flavour right now
    public void checkPromo(boolean promoChecked) throws InputMismatchException, NotOption {
        System.out.println(promoFruit.getName() + " jams are very popular today!");
        System.out.println("These jams are worth " + promoRate + "x more!");

        for (Jam current : jamInventory) {
            if (current.getFlavours().contains(promoFruit)) {
                current.setPromotion(promoRate);
            }
        }
        for (Jam current : cellarStorage) {
            if (current.getFlavours().contains(promoFruit)) {
                current.setPromotion(promoRate);
            }
        }
        store();
    }

    // MODIFIES: this
    // EFFECTS: generates the daily promo and adjusts the price of jam
    public Fruit generateDailyPromo() {
        Random random = new Random();
        int range = (3 - 0) + 1;
        int value = (int)(Math.random() * range) + 0;

        ArrayList<Fruit> randomFruit = new ArrayList<>();
        Fruit strawberry = new Fruit("Strawberry");
        Fruit blueberry = new Fruit("Blueberry");
        Fruit grape = new Fruit("Grape");
        Fruit peach = new Fruit("Peach");

        randomFruit.add(strawberry);
        randomFruit.add(blueberry);
        randomFruit.add(grape);
        randomFruit.add(peach);

        return randomFruit.get(value);
    }

    public double generatePromoRate() {
        double value = new Random().nextDouble() + 1;
        return value;
    }

    // MODIFIES: this
    // EFFECTS: pass the day
    public void bedroom() throws InputMismatchException, NotOption {
        System.out.println("Bedroom                      Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select what you would like to do.");
        System.err.println("1. Sleep");
        System.out.println("2. Check bills");
        System.out.println("0. Return to main menu");
        
        int input = scanner.nextInt();

        if (input == 1) {
            clear();
            sleep();
        } else if (input == 2) {
            clear();
            checkBills();
        } else if (input == 0) {
            clear();
        } else {
            throw new NotOption();
        }
    }

    // MODIFIES: this
    // EFFECTS: ends the current day and goes onto the next
    public void sleep() throws InputMismatchException {
        System.out.println("You drift off to sleep...");
        if (days == 7 && quota > 0) {
            isRunning = false;
        } else if (days == 1 && quota == 0) {
            quota = (weeks + 1) * 5;
        }
        weeks = weeks + days / 7;
        days = days % 7 + 1;
        for (Fruit current : crops) {
            if (current.getWateredStatus()) {
                current.setDaysGrown(current.getDaysGrown() + 1);
            }
            current.setWateredStatus(false);
            if (current.getDaysGrown() >= current.getGrowTime()) {
                current.setGrowingStatus(false);
            }
        }

        setDailyPromo();
    }

    // MODIFIES: this
    // EFFECTS: resets and sets the daily promos
    public void setDailyPromo() {
        for (Jam current : jamInventory) {
            current.setPromotion(1);
        }
        for (Jam current : cellarStorage) {
            current.setPromotion(1);
        }
        promoFruit = generateDailyPromo();
        promoRate = Math.floor(generatePromoRate() * 100) / 100;
    }


    // MODIFIES: this
    // EFFECTS: check and pay your weekly bills
    public void checkBills() throws InputMismatchException, NotOption {
        System.out.println("You need to pay $" + quota + " for this week.");
        System.out.println("1. Pay your bills");
        System.out.println("0. Cancel");

        int input = scanner.nextInt();

        if (input == 1 && money >= quota) {
            money = money - quota;
            quota = 0;
            System.out.println("Bills paid!");
        } else if (input == 1 && money < quota) {
            System.out.println("Not enough funds :(");
        } else if (input != 0) {
            throw new NotOption();
        }
        bedroom();
    }

    // EFFECTS: displays the game over screen
    public void gameOver() {
        System.out.println("GAME OVER                     Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Thank you for playing!");
        System.out.println("You made a total of $" + totalMoney + ".");
        isRunning = false;
    }

    // EFFECTS: clears the screen each time the user changes menus
    public void clear() {
        System.out.println("\033[2J");
        System.out.flush();
    }

}
