package ui;

import model.Fruit;
import model.Jam;

import java.util.Scanner;
import java.util.ArrayList;

// a game where you make and sell jam
public class JamGame {
    private int days;
    private int weeks;

    private Scanner scanner;
    private boolean isRunning;

    private ArrayList<Jam> cellarStorage;
    private ArrayList<Jam> jamInventory;
    private ArrayList<Fruit> fruitInventory;
    private ArrayList<Jam> recipes;

    private double money;
    private double quota;
    private double totalMoney;

    // EFFECTS: creates the JamGame object in the console + introduction
    public JamGame() {
        init();

        System.out.println("Welcome to Jam Simulator!     Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Make and sell jam to meet your weekly quota!");
        System.out.println("");
        System.out.println("You've received $5 to start ^_^");
        System.out.println("");
        System.out.println("");
        System.out.println("Press any button to continue.");

        String input = scanner.nextLine();

        System.out.println("\033[2J");
        System.out.flush();

        while(isRunning) {
            handleMenu();
        }

        quit();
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

        money = 5;
        quota = 10;
        totalMoney = 5; 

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
    public void handleMenu() {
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
        }
    }

    // MODIFIES: this
    // EFFECTS: retreive or store jam
    public void cellar() {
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
        }
    }

    // MODIFIES: this
    // EFFECTS: lets the user take jam from their inventory and store it in the cellar
    public void storeJam() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: lets the user take jam from the cellar and store it in their inventory
    public void retreiveJam() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: make jam and store the recipe
    public void kitchen() {
        System.out.println("Kitchen                      Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select what you would like to do.");
        System.out.println("1. Make jam!");
        System.out.println("2. Check inventory");
        System.out.println("0. Return to main menu");
        
        int input = scanner.nextInt();

        if (input == 1) {
            clear();
            makeJam();
        } else if (input == 2) {
            clear();
            inventory();
        } else if (input == 0) {
            clear();
        }
    }

    // MODIFIES: this
    // EFFECTS: make Jam and store it in your cellar, inventory, or sell it
    public void makeJam() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: plant and harvest crops
    public void greenhouse() {
        int cropsNeedWatering = getCropsNeedWatering();
        int plots = 0;

        System.out.println("Greenhouse                   Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Please select what you would like to do.");
        System.out.println("1. Tend to crops: " + cropsNeedWatering + " crops need watering");
        System.out.println("2. Plant seeds");
        System.out.println("0. Return to main menu");
        
        int input = scanner.nextInt();

        if (input == 1) {
            clear();
            tendCrops();
        } else if (input == 2) {
            clear();
            plantCrops();
        } else if (input == 0) {
            clear();
        }
    }

    // EFFECTS: returns the amount of crops that are planted and need to be watered
    public int getCropsNeedWatering() {
       return -1; //stub
    }

    // MODIFIES: this
    // EFFECTS: water growing crops and harvest any fully grown crops
    public void tendCrops() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: choose seeds from your inventory to plant
    public void plantCrops() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: sell jam or buy crops
    public void store() {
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
            checkPromo();
        } else if (input == 0) {
            clear();
        }
    }

    // MODIFIES: this
    // EFFECTS: select a Jam from your inventory and sell it
    public void sellJam() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: select a seed to buy if you have enough money
    public void buySeeds() {
        //stub
    }

    // EFFECTS: check the most popular and least popular jam flavours right now
    public void checkPromo() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: pass the day
    public void bedroom() {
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
        }
    }

    // MODIFIES: this
    // EFFECTS: ends the current day and goes onto the next
    public void sleep() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: check and pay your weekly bills
    public void checkBills() {
        //stub
    }
    
    // MODIFIES: this
    // EFFECTS: ends the program
    public void quit() {
        System.out.println("Jam Simulator                Day " + days + ", Week " + weeks);
        System.out.println("===========================================");
        System.out.println("Thank you for playing!");
    }

    // EFFECTS: displays the user's current inventory of jam, fruit, and money
    public void inventory() {
        //stub
    }

    // EFFECTS: clears the screen each time the user changes menus
    public void clear() {
        System.out.println("\033[2J");
        System.out.flush();
    }
}
