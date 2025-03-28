package ui;

import model.Fruit;
import model.GameState;
import model.Inventory;
import model.Jam;
import model.JamGame;
import persistence.JsonReader;
import persistence.JsonWriter;
import exceptions.*;

import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;

// a game where you make and sell jam
public class JamGameApp {
    private static final String JSON_STORE = "./data/save.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private Scanner scanner;
    private int input;
    private boolean isRunning;

    private JamGame jamGame;
    private int name;

    // EFFECTS: creates the JamGame object in the console + introduction
    public JamGameApp() throws FileNotFoundException {
        init();
    }

    // EFFECTS: starts the main game loop
    public void gameLoop() throws FileNotFoundException {
        System.out.print("Welcome to Jam Simulator!     ");
        divider("");
        System.out.println("Make and sell jam to meet your weekly quota! ($5) \n");
        System.out.println("You've received $5 to start ^_^ \n \n");
        System.out.println("Press any button to continue.");

        String press = scanner.nextLine();

        clear();

        // main game loop
        while (isRunning) {
            try {
                handleMenu();
            } catch (InputMismatchException e) { // input is not an int
                scanner.next();
                System.out.println("Please type a number!");
            } catch (IndexOutOfBoundsException e) { // input is an int but is greater than arraylist
                System.out.println("Please type the proper number!");
            } catch (NotOption e) { // input is an int but not an option
                System.out.println("Please choose a valid option.");
            }
        }

        gameOver();
    }

    // MODIFIES: this
    // EFFECTS: initializes the application
    public void init() throws FileNotFoundException {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        scanner = new Scanner(System.in);
        isRunning = true;
        jamGame = new JamGame(new GameState(), new Inventory());
        name = 1;

        jamGame.getGameState().setPromoFruit(jamGame.generateDailyPromo());
        jamGame.getGameState().setPromoRate(Math.floor((new Random().nextDouble() + 1) * 100) / 100);
    }

    // EFFECTS: displays the main menu's commands
    public void menu() {
        divider("main");
        System.out.println("1. Kitchen    - make some jam!");
        System.out.println("2. Jam Cellar - check your inventory");
        System.out.println("3. Greenhouse - check on your crops");
        System.out.println("4. Store      - sell and buy");
        System.out.println("5. Bedroom    - honkshoomimimi");
        System.out.println("6. Save/Load  - save your progress");
        System.out.println("0. Exit");
    }

    // EFFECTS: handles the user inputs in the main menu
    public void handleMenu() throws InputMismatchException, NotOption, FileNotFoundException {
        menu();

        input = scanner.nextInt();
        
        clear();
        
        if (input == 1) {
            kitchen();
        } else if (input == 2) {
            cellar();
        } else if (input == 3) {
            greenhouse();
        } else if (input == 4) {
            store();
        } else if (input == 5) {
            bedroom();
        } else if (input == 6) {
            printSave();
        } else if (input == 0) {
            isRunning = false;
        } else {
            throw new NotOption();
        }
    }

    // MODIFIES: this
    // EFFECTS: the user can make jam and store the recipes after
    public void kitchen() throws InputMismatchException, NotOption {
        divider("kitchen");
        System.out.println("1. Make jam!");
        System.out.println("2. View recipes");
        System.out.println("3. Check fruit stock");
        System.out.println("0. Return to main menu");
        
        input = scanner.nextInt();

        clear();
        if (input == 1) {
            makeJam();
        } else if (input == 2) {
            viewRecipes();
        } else if (input == 3) {
            fruitInventory();
            kitchen();
        } else if (input != 0) {
            throw new NotOption();
        }
        clear();
    }

    // MODIFIES: this
    // EFFECTS: starts the jam making process for the user
    public void makeJam() throws InputMismatchException, IndexOutOfBoundsException, NotOption {
        divider("kitchen");

        Jam jam;
        ArrayList<Fruit> currentFlavours = addFlavour(new ArrayList<>());
        if (currentFlavours.size() == 1) {
            jam = new Jam(currentFlavours.get(0));
        } else if (currentFlavours.size() == 2) {
            jam = new Jam(currentFlavours.get(0), currentFlavours.get(1));
        } else {
            jam = new Jam(currentFlavours.get(0), currentFlavours.get(1), currentFlavours.get(2));
        }
        jamGame.getInv().getJamInventory().add(jam);
        recipes(jam);
        kitchen();
    }

    // MODIFIES: this
    // EFFECTS: adds a flavour to the jam and returns the list of flavours (up to 3)
    public ArrayList<Fruit> addFlavour(ArrayList<Fruit> flavours) throws InputMismatchException {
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
            // once the user puts an ingredient into the jam they must finish making it
            
            input = scanner.nextInt();
            // input = the index of the fruit in their inventory

            if (input <= 4 && input >= 1) {
                try {
                    flavours.add(selectedFlavour(input));
                } catch (NoFruit e) {
                    System.out.println("You don't have enough fruit! Please select something else.");
                }
            } else if (input != 0) {
                System.out.println("Please choose one of the provided options."); 
                // not using NotOption so user doesn't lose fruit used to make current jam
            }
        } while (input != 0 && flavours.size() < 3);
        
        return flavours;
    }

    // EFFECTS: takes an input and returns the associated fruit, using it to make jam
    public Fruit selectedFlavour(int input2) throws NoFruit {
        String name = "";

        if (input2 == 1) {
            name = "Strawberry";
        } else if (input2 == 2) {
            name = "Blueberry";
        } else if (input2 == 3) {
            name = "Grape";
        } else {
            name = "Peach";
        }

        if (jamGame.fruitAmount(name) == 0) {
            throw new NoFruit();
        } 
        
        // minuses one from the quantity of the fruit used
        jamGame.getInv().getFruitInventory().get(input2 - 1).setQuantity(jamGame.fruitAmount(name) - 1);

        return new Fruit(name);
    }

    // MODIFIES: this
    // EFFECTS: stores the current jam into the recipe book
    public void recipes(Jam jam) throws InputMismatchException, NotOption {
        System.out.println("Would you like to record the recipe?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        input = scanner.nextInt();

        if (input == 1) {
            jamGame.getInv().getRecipes().add(jam);
        } else if (input != 2) {
            throw new NotOption();
        }
    }

    // EFFECTS: view the recipes stored
    public void viewRecipes() throws NotOption {
        int counter = 1;
        
        if (jamGame.getInv().getRecipes().isEmpty()) {
            System.out.println("Empty");
        } else {
            for (Jam current : jamGame.getInv().getRecipes()) {
                System.out.println(counter + ". " + getStringFlavours(current) + " jam | Price: " + current.getPrice());
            }
        }
        System.out.println("0. Return to main menu");
                
        input = scanner.nextInt();

        if (input == 0) {
            kitchen();
        } else {
            throw new NotOption();
        }
    }


    // MODIFIES: this
    // EFFECTS: retreive or store jam
    public void cellar() throws InputMismatchException, NotOption {
        divider("cellar");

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

        if (!jamGame.getInv().getJamInventory().isEmpty()) {
            counter = 1;

            for (Jam current : jamGame.getInv().getJamInventory()) {
                System.out.println(counter + ". " + getStringFlavours(current) + " jam | Price: " + current.getPrice());
                counter++;
            }
        } else {
            System.out.println("Empty");
        }

        System.out.println("");
    }

    // EFFECTS: displays the user's current inventory of fruit
    public void fruitInventory() throws InputMismatchException {
        System.out.println("1. Strawberries: " + jamGame.fruitAmount("Strawberry"));
        System.out.println("2. Blueberries: " + jamGame.fruitAmount("Blueberry"));
        System.out.println("3. Grapes: " + jamGame.fruitAmount("Grape"));
        System.out.println("4. Peaches: " + jamGame.fruitAmount("Peach") + "\n");
    }

    // EFFECTS: takes a jam and returns a string of all of its flavours.
    public String getStringFlavours(Jam jam) {
        String flavours = jam.getFlavours().get(0).getName();

        if (jam.getFlavours().size() > 1) {
            for (int x = 1; x < jam.getFlavours().size(); x++) {
                flavours = flavours + ", " + jam.getFlavours().get(x).getName();
            }
        }

        return flavours;
    }

    // MODIFIES: this
    // EFFECTS: plant and harvest crops
    public void greenhouse() throws InputMismatchException, NotOption {
        int cropsNeedWatering = jamGame.getCropsNeedWatering();
        int cropsHarvestable = jamGame.getCropsHarvestable();

        divider("greenhouse");
        System.out.println("1. Water crops    - " + cropsNeedWatering + " crops need watering");
        System.out.println("2. Harvest plants - " + cropsHarvestable + " crops can be harvested");
        System.out.println("3. Inspect crops  - " + "check growing crops");
        System.out.println("0. Return to main menu");

        input = scanner.nextInt();

        clear();
        if (input == 1) {
            tendCrops();
        } else if (input == 2) {
            harvest();
        } else if (input == 3) {
            cropInventory();
        } else if (input != 0) {
            throw new NotOption();
        }
        clear();
    }

    // MODIFIES: this
    // EFFECTS: water growing crops
    public void tendCrops() throws InputMismatchException, NotOption {
        jamGame.water();
        System.out.println("All crops were watered!");
        greenhouse();
    }

    // MODIFIES: this
    // EFFECTS: harvest all plants that can be harvested
    public void harvest() throws InputMismatchException, NotOption {
        jamGame.harvestCrops();
        System.out.println("All crops were harvested!");
        greenhouse();
    }

    // EFFECTS: displays all crops with their names and days til grown
    public void cropInventory() throws InputMismatchException, NotOption {
        int counter = 1;
        if (jamGame.getInv().getCrops().isEmpty()) {
            System.out.println("No crops planted");
        }
        for (Fruit current : jamGame.getInv().getCrops()) {
            int daysLeft = (current.getGrowTime() - current.getDaysGrown()) + 1;
            System.out.println(counter + ". " + current.getName() + " | Days Left: " + daysLeft);
            counter++;
        }
        greenhouse();
    }

    // MODIFIES: this
    // EFFECTS: sell jam or buy crops
    public void store() throws InputMismatchException, NotOption {
        divider("store");
        System.out.println("1. Sell jam");
        System.out.println("2. Buy seeds");
        System.out.println("3. Check promotions");
        System.out.println("0. Return to main menu");

        input = scanner.nextInt();

        clear();
        if (input == 1) {
            sellJam();
        } else if (input == 2) {
            buySeeds();
        } else if (input == 3) {
            checkPromo();
        } else if (input != 0) {
            throw new NotOption();
        }
        clear();
    }

    // MODIFIES: this
    // EFFECTS: select a Jam from your inventory and sell it
    public void sellJam() throws InputMismatchException, IndexOutOfBoundsException, NotOption {
        int counter = 1;

        System.out.println("Select a jam to sell.");
        for (Jam current : jamGame.getInv().getJamInventory()) {
            System.out.println(counter + ". " + getStringFlavours(current) + " jam | Price: " + current.getPrice());
            counter++;
        }
        System.out.println("0. Cancel");

        input = scanner.nextInt();

        if (input <= jamGame.getInv().getJamInventory().size() && input > 0) {
            jamGame.sell(jamGame.getInv().getJamInventory().get(input - 1));
            System.out.println("Sold!");
        } else if (input != 0) {
            throw new NotOption();
        }

        store();    
    }

    // MODIFIES: this
    // EFFECTS: displays storefront and allows users to select a seed to buy
    public void buySeeds() throws InputMismatchException, NotOption {
        System.out.println("You have $" + jamGame.getInv().getMoney());
        System.out.println("1. ($2.00) Strawberry seeds - 3 days");
        System.out.println("2. ($1.00) Blueberry seeds  - 1 day");
        System.out.println("3. ($1.20) Grape seeds      - 2 days");
        System.out.println("4. ($4.50) Peach seeds      - 6 days");
        System.out.println("0. Cancel");

        input = scanner.nextInt();

        if (input <= 4 && input > 0) {
            try {
                jamGame.spendMoney(input);
            } catch (NoMoney e) {
                System.out.println("You don't have enough money!");
            }
        } else if (input != 0) {
            throw new NotOption();
        }

        store();
    }

    // EFFECTS: check the most popular jam flavour right now
    public void checkPromo() throws InputMismatchException, NotOption {
        System.out.println(jamGame.getGameState().getPromoFruit() + " jams are very popular today!");
        System.out.println("These jams are worth " + jamGame.getGameState().getPromoRate() + "x more!");

        jamGame.updateJamPrices();
        store();
    }

    // MODIFIES: this
    // EFFECTS: pass the day
    public void bedroom() throws InputMismatchException, NotOption {
        divider("bedroom");
        System.err.println("1. Sleep");
        System.out.println("2. Check bills");
        System.out.println("0. Return to main menu");
        
        input = scanner.nextInt();

        clear();
        if (input == 1) {
            sleep();
        } else if (input == 2) {
            checkBills();
        } else if (input != 0) {
            throw new NotOption();
        }
        clear();
    }

    // MODIFIES: this
    // EFFECTS: ends the current day and goes onto the next
    public void sleep() throws InputMismatchException {
        System.out.println("You drift off to sleep...");

        try {
            jamGame.metQuota();
        } catch (NoMoney e) {
            isRunning = false;
        }

        jamGame.updateDate();
        jamGame.updateCrops();
        jamGame.setDailyPromo();
    }

    // MODIFIES: this
    // EFFECTS: check and pay your weekly bills
    public void checkBills() throws InputMismatchException, NotOption {
        System.out.println("You need to pay $" + jamGame.getGameState().getQuota() + " for this week.");
        System.out.println("1. Pay your bills");
        System.out.println("0. Cancel");

        input = scanner.nextInt();

        if (input == 1) {
            try {
                jamGame.payBills();
                System.out.println("Bills paid!");
            } catch (NoMoney e) {
                System.out.println("Not enough funds :(");
            }
        } else if (input != 0) {
            throw new NotOption();
        }

        bedroom();
    }

    // EFFECTS: prints the save and load menu
    public void printSave() throws InputMismatchException, NotOption, FileNotFoundException {
        divider("save");
        System.out.println("Please note that the program only saves after you close it!");
        System.out.println("1. Save current progress");
        System.out.println("2. Load previous progress");
        System.out.println("0. Cancel");

        input = scanner.nextInt();

        if (input == 1) {
            saveJamGame();
        } else if (input == 2) {
            loadJamGame();
        } else if (input != 0) {
            throw new NotOption();
        }
        clear();
    }

    // EFFECTS: saves current user progress to a file
    protected void saveJamGame() throws FileNotFoundException {
        try {
            jsonWriter.open();
            jsonWriter.write(jamGame);
            jsonWriter.close();
            jamGame.setSaveName(name);
            System.out.println("Saved to SAVE FILE " + jamGame.getSaveName() + " from " + JSON_STORE);
            name++;
        } catch (FileNotFoundException e) {
            System.out.println("Cannot find SAVE FILE " + jamGame.getSaveName() + JSON_STORE);
            throw new FileNotFoundException();
        }
    }

    // MODIFIES: this
    // EFFECTS: loads past user data from a file
    protected void loadJamGame() throws FileNotFoundException {
        try {
            jamGame = jsonReader.read();
            System.out.println("Loaded SAVE FILE " + jamGame.getSaveName() + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Cannot read from SAVE FILE " + jamGame.getSaveName() + JSON_STORE);
            throw new FileNotFoundException();
        }
    }

    // MODIFIES: this
    // EFFECTS: displays the game over screen
    public void gameOver() {
        System.out.println("GAME OVER                     ");
        System.out.println("===========================================");
        System.out.println("Thank you for playing!");
        System.out.println("You made a total of $" + jamGame.getGameState().getTotalMoney() + ".");
        isRunning = false;
    }

    // EFFECTS: clears the screen each time the user changes menus
    public void clear() {
        System.out.println("\033[2J");
        System.out.flush();
    }

    // EFFECTS: generates the screen title, divider, and dates
    public void divider(String location) {
        if (location.equals("main")) {
            System.out.print("Jam Simulator                ");
        } else if (location.equals("kitchen")) {
            System.out.print("Kitchen                      ");
        } else if (location.equals("cellar")) {
            System.out.print("Cellar                       ");
        } else if (location.equals("greenhouse")) {
            System.out.print("Greenhouse                   ");
        } else if (location.equals("store")) {
            System.out.print("Store                        ");
        } else if (location.equals("bedroom")) {
            System.out.print("Bedroom                      ");
        } else if (location.equals("save")) {
            System.out.print("SAVE/LOAD                    ");
        }
        System.out.println("Day " + jamGame.getGameState().getDays() + ", Week " + jamGame.getGameState().getWeeks());
        System.out.println("===========================================");
        System.out.println("Please select what you would like to do.");
    }

    // EFFECTS: returns the gameState of the current jam game app
    public GameState getGameState() {
        return jamGame.getGameState();
    }

    // EFFECTS: returns the inventory of the current jam game app
    public Inventory getInventory() {
        return jamGame.getInv();
    }

    // EFFECTS: returns the jamgame of the current jam game app
    public JamGame getJamGame() {
        return jamGame;
    }

}
