package ui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import exceptions.NoMoney;
import exceptions.NotOption;
import model.Fruit;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class JamGameGUI extends JFrame implements WindowListener {
    private static String BLANK = "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0";
    
    private JLabel label;
    private JButton button;
    private JPanel infoPanel;
    private JPanel panel1;
    private JPanel panel2;
    private JamGameApp jamGame;

    // EFFECTS: initializes jamgame's gui
    public JamGameGUI(JamGameApp jamGame) {
        this.jamGame = jamGame;

        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(this);
        setSize(1000, 700);
        setLayout(new BorderLayout());
        setVisible(true);
        setLocationRelativeTo(null);

        infoPanel = new JPanel();
        panel1 = new JPanel();
        panel2 = new JPanel();

        start();
    }

    // MODIFIES: this
    // EFFECTS: constructs the starting menu gui
    public void start() {
        clearMenu();
        label = new JLabel();

        button = makeButton("Start");
        button.addActionListener(e -> mainMenu());

        ImageIcon image = new ImageIcon("src/main/ui/jamSim.png");
        label.setIcon(image);
        panel1.add(label);

        String text = "<center>" + "Make and sell jam to meet your weekly quota! ($5)" + "<br />";
        text += "You've received $5 to start ^_^ Press any button to continue.";
        label = new JLabel("<html>" + text + "</html>");
        panel1.add(label);

        panel2.add(button);

        add(infoPanel, BorderLayout.BEFORE_FIRST_LINE);
        add(panel1, BorderLayout.CENTER);
        add(panel2, BorderLayout.PAGE_END);

    }

    // EFFECTS: displays the buttons on the main menu
    public void mainMenu() {
        clearMenu();
        displayInfo("Main Menu" + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0" + " | ");
        
        // button = makeButton("Kitchen");
        // button.addActionListener(e -> kitchenMenu());
        // panel1.add(button);
        //
        // button = makeButton("Jam Cellar");
        // button.addActionListener(e -> cellarMenu());
        // panel1.add(button);

        button = makeButton("Greenhouse");
        button.addActionListener(e -> greenhouseMenu());
        panel2.add(button);

        button = makeButton("Store");
        button.addActionListener(e -> storeMenu());
        panel2.add(button);

        // button = makeButton("Bedroom");
        // button.addActionListener(e -> bedroomMenu());
        // panel1.add(button);

        button = makeButton("Save");
        button.addActionListener(e -> saveMenu());
        panel2.add(button);

        button = makeButton("Load");
        button.addActionListener(e -> loadMenu());
        panel2.add(button);

        button = makeButton("Exit");
        button.addActionListener(e -> System.exit(0));
        panel2.add(button);

    }

    // // EFFECTS: displays the kitchen menu
    // public void kitchenMenu() {
   
    // }

    // // EFFECTS: displays the cellar menu
    // public void cellarMenu() {
        
    // }

    // EFFECTS: displays the greenhouse menu
    public void greenhouseMenu() {
        clearMenu();
        displayInfo("Greenhouse" + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0 | ");

        button = makeButton("Water Crops - " + jamGame.getJamGame().getCropsNeedWatering() + " crops need watering");
        button.addActionListener(e -> {
            jamGame.getJamGame().water();
            // i wanna figure out how to change it on click
        });
        panel2.add(button);

        button = makeButton("Inspect Crops - check current crops");
        button.addActionListener(e -> cropInventoryMenu());
        panel2.add(button);

        button = makeButton("Return to main menu");
        button.addActionListener(e -> mainMenu());
        panel2.add(button);

    }

    // EFFECTS: displays all crops that are currently growing
    public void cropInventoryMenu() {
        clearMenu();
        displayInfo("Greenhouse" + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0 | ");

        JTextArea textArea = new JTextArea();
        if (jamGame.getInventory().getCrops().isEmpty()) {
            textArea.append("No crops");
        } else {
            ArrayList<Fruit> crops = jamGame.getInventory().getCrops();
            int counter = 1;

            for (Fruit current : crops) {
                int daysLeft = (current.getGrowTime() - current.getDaysGrown()) + 1;
                textArea.append(counter + ". " + current.getName() +  " | Days Left: " + daysLeft + "\n");
                counter++;
            }
        }

        panel1.add(textArea);
        
        button = makeButton("Show only unwatered crops");
        button.addActionListener(e -> unwateredCropMenu());
        panel2.add(button);

        button = makeButton("Return to greenhouse");
        button.addActionListener(e -> greenhouseMenu());
        panel2.add(button);
    }

    // EFFECTS: displays all crops that are unwatered
    public void unwateredCropMenu() {
        clearMenu();
        displayInfo("Greenhouse" + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0 | ");

        JTextArea textArea = new JTextArea();
        if (jamGame.getInventory().getCrops().isEmpty()) {
            textArea.append("No crops");
        } else {
            ArrayList<Fruit> crops = jamGame.getInventory().getCrops();
            int counter = 1;

            for (Fruit current : crops) {
                if (!current.getWateredStatus()) {
                    int daysLeft = (current.getGrowTime() - current.getDaysGrown()) + 1;
                    textArea.append(counter + ". " + current.getName() +  " | Days Left: " + daysLeft + "\n");
                    counter++;
                }
            }
        }
        panel1.add(textArea);
        
        button = makeButton("Show all crops");
        button.addActionListener(e -> cropInventoryMenu());
        panel2.add(button);

        button = makeButton("Return to greenhouse");
        button.addActionListener(e -> greenhouseMenu());
        panel2.add(button);
    }

    // EFFECTS: displays the store menu
    public void storeMenu() {
        clearMenu();
        displayInfo("Store" + BLANK + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0" + " | ");

        button = makeButton("Buy Seeds");
        button.addActionListener(e -> seedMenu());
        panel2.add(button);

        button = makeButton("Return to main menu");
        button.addActionListener(e -> mainMenu());
        panel2.add(button);

    }

     // EFFECTS: menu to buy seeds
     public void seedMenu() {
        clearMenu();
        displayInfo("Store" + BLANK + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0" + " | ");

        String text = "1. ($2.00) Strawberry seeds - 3 days" + "<br />";
        text += "2. ($1.00) Blueberry seeds  - 1 day" + "<br />";
        text += "3. ($1.20) Grape seeds      - 2 days" + "<br />";
        text += "4. ($4.50) Peach seeds      - 6 days" + "<br />";

        panel1.add(new JLabel("<html>" + text + "</html>"));

        seedMenuButtons1();
        seedMenuButtons2();

        button = makeButton("Cancel");
        button.addActionListener(e -> storeMenu());
        panel2.add(button);
    }

    // EFFECTS: creates the strawberry and blueberry buttons for the seed menu
    public void seedMenuButtons1() {
        // strawberries
        button = makeButton("Buy Strawberries");
        button.addActionListener(e -> {
            try {
                jamGame.getJamGame().spendMoney(1);
                panel1.add(new JLabel("<html>" + "Purchased Strawberry Seeds!" + "</html>"));
                infoPanel.removeAll();
            } catch (NoMoney e1) {
                panel1.add(new JLabel("<html>" + "You don't have enough money!" + "</html>"));
                infoPanel.removeAll();
            }
            displayInfo("Store" + BLANK + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0" + " | ");
            repaint();
            revalidate();
        }); // try catch was autogenerated by quickfix
        panel2.add(button);

        // blueberries
        button = makeButton("Buy Blueberries");
        button.addActionListener(e -> {
            try {
                jamGame.getJamGame().spendMoney(2);
                panel1.add(new JLabel("<html>" + "Purchased Blueberry Seeds!" + "</html>"));
                infoPanel.removeAll();
            } catch (NoMoney e1) {
                panel1.add(new JLabel("<html>" + "You don't have enough money!" + "</html>"));
                infoPanel.removeAll();
            }
            displayInfo("Store" + BLANK + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0" + " | ");
            repaint();
            revalidate();
        }); // try catch was autogenerated by quickfix
        panel2.add(button);
    }

    // EFFECTS: creates the grape and peach buttons for the seed menu
    public void seedMenuButtons2() {
        // grape
        button = makeButton("Buy Grapes");
        button.addActionListener(e -> {
            try {
                jamGame.getJamGame().spendMoney(3);
                panel1.add(new JLabel("<html>" + "Purchased Grape Seeds!" + "</html>"));
                infoPanel.removeAll();
            } catch (NoMoney e1) {
                panel1.add(new JLabel("<html>" + "You don't have enough money!" + "</html>"));
                infoPanel.removeAll();
            }
            displayInfo("Store" + BLANK + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0" + " | ");
            repaint();
            revalidate();
        }); // try catch was autogenerated by quickfix
        panel2.add(button);

        // blueberries
        button = makeButton("Buy Peaches");
        button.addActionListener(e -> {
            try {
                jamGame.getJamGame().spendMoney(4);
                panel1.add(new JLabel("<html>" + "Purchased Peach Seeds!" + "</html>"));
                infoPanel.removeAll();
            } catch (NoMoney e1) {
                panel1.add(new JLabel("<html>" + "You don't have enough money!" + "</html>"));
                infoPanel.removeAll();
            }
            displayInfo("Store" + BLANK + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0" + " | ");
            repaint();
            revalidate();
        }); // try catch was autogenerated by quickfix
        panel2.add(button);
    }

    // // EFFECTS: displays the bedroom menu
    // public void bedroomMenu() {
        
    // }

    // EFFECTS: displays the save menu
    public void saveMenu() {
        clearMenu();
        displayInfo("Save" + BLANK + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0" + " | ");
        try {
            jamGame.saveJamGame();
            panel1.add(new JLabel("Saved game."));
        } catch (FileNotFoundException e) {
            panel1.add(new JLabel("Could not save game"));
        }
        repaint();
        revalidate();

        button = makeButton("Return to main menu");
        button.addActionListener(e -> mainMenu());
        panel2.add(button);
    }

    // EFFECTS: displays the load menu
    public void loadMenu() {
        clearMenu();
        displayInfo("Load" + BLANK + BLANK + BLANK + "\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0\u00A0" + " | ");
        try {
            jamGame.loadJamGame();
            panel1.add(new JLabel("Loaded game."));
        } catch (FileNotFoundException e) {
            panel1.add(new JLabel("Could not load game"));
        }
        repaint();
        revalidate();

        button = makeButton("Return to main menu");
        button.addActionListener(e -> mainMenu());
        panel2.add(button);
    }

    // EFFECTS: displays the title for each menu
    public void displayInfo(String title) {
        String text = "Day: " + jamGame.getGameState().getDays() + " | ";
        text += "Week: " + jamGame.getGameState().getWeeks() + " | ";
        text += "Money: $" + jamGame.getInventory().getMoney() + "<br />";
        infoPanel.add(new JLabel("<html>" + title + text + "===========================================" + "<html>"));
 
    }

    // EFFECTS: resets and clears the menus
    public void clearMenu() {
        infoPanel.setVisible(false);
        panel1.setVisible(false);
        panel2.setVisible(false);

        infoPanel.removeAll();
        panel1.removeAll();
        panel2.removeAll();

        infoPanel.setPreferredSize(new Dimension(100, 100));
        panel1.setPreferredSize(new Dimension(100, 100));
        panel2.setPreferredSize(new Dimension(100, 100));
        
        infoPanel.setVisible(true);
        panel1.setVisible(true);
        panel2.setVisible(true);
    }

    // EFFECTS: takes in a text and makes a button labelled with that text
    public JButton makeButton(String text) {
        JButton button = new JButton(text);
        add(button);

        return button;
    }

    // UNUSED
    public void windowActivated(WindowEvent e) {}
    // UNUSED
    public void windowIconified(WindowEvent e) {}
    // UNUSED
    public void windowOpened(WindowEvent e) {}
    // UNUSED
    public void windowDeiconified(WindowEvent e) {}
    // UNUSED
    public void windowDeactivated(WindowEvent e) {}
    // UNUSED
    public void windowClosing(WindowEvent e) {}

    // EFFECTS: prints the event log to console after closing
    @Override
    public void windowClosed(WindowEvent e) {
        // stub
    }
    
}