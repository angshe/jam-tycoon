package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.JamGame;
import model.Event;
import model.EventLog;
import model.Fruit;
import model.GameState;
import model.Inventory;
import model.Jam;

// a reader that reads JamGame from JSON data stored in file
// code is based on the example provided by the 210 Github: 
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class JsonReader {
    private String source;
 
    // EFFECTS: constructs a reader which will read the given source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads jamgame from file and returns it, throwing an
    //          IOException if an error occurs while reading data from file
    public JamGame read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        EventLog.getInstance().logEvent(new Event("Loaded file"));
        return parseJamGame(jsonObject);
    }

    // EFFECTS: reads source file and returns it as a string
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses JamGame from JSON object and returns it
    private JamGame parseJamGame(JSONObject jsonObject) {
        JamGame jg = new JamGame(new GameState(), new Inventory());
        jg.setSaveName(jsonObject.getInt("save name"));
        addGameState(jg, jsonObject);
        addInventory(jg, jsonObject);
        return jg;
    }

    // MODIFIES: jg
    // EFFECTS: parses gamestate from JSON object and adds them to JamGame
    private void addGameState(JamGame jg, JSONObject jsonObject) {
        JSONObject jsonGS = jsonObject.getJSONObject("game state");
        GameState gs = new GameState();
        
        gs.setDays(jsonGS.getInt("days"));
        gs.setWeeks(jsonGS.getInt("weeks"));
        gs.setPromoFruit(jsonGS.getString("promo fruit"));
        gs.setPromoRate(jsonGS.getDouble("promo rate"));
        gs.setQuota(jsonGS.getDouble("quota"));
        gs.setTotalMoney(jsonGS.getDouble("total money"));
        gs.setSold(addJamList(jsonGS, "sold"));

        jg.setGameState(gs);
    }

    // MODIFIES: jg
    // EFFECTS: parses inventory from JSON object and adds them to JamGame
    private void addInventory(JamGame jg, JSONObject jsonObject) {
        JSONObject jsonInv = jsonObject.getJSONObject("inv");
        Inventory inv = new Inventory();

        inv.setJamInventory(addJamList(jsonInv, "jam inv"));
        inv.setFruitInventory(addFruitList(jsonInv, "fruit inv"));
        inv.setCrops(addFruitList(jsonInv, "crops"));
        inv.setRecipes(addJamList(jsonInv, "recipes"));
        inv.setMoney(jsonInv.getDouble("money"));

        jg.setInv(inv);
    }


    // MODIFIES: jg
    // EFFECTS: parses a jamList from JSON object and returns the list
    private ArrayList<Jam> addJamList(JSONObject jsonObject, String name) {
        JSONArray jsonArray = jsonObject.getJSONArray(name);
        ArrayList<Jam> jamList = new ArrayList<>();

        for (Object json : jsonArray) {
            JSONObject next = (JSONObject) json;
            jamList.add(addJam(next));
        }

        return jamList;
    }

    // MODIFIES: jg
    // EFFECTS: parses a jamList from JSON object and returns the list
    private ArrayList<Fruit> addFruitList(JSONObject jsonObject, String name) {
        JSONArray jsonArray = jsonObject.getJSONArray(name);
        ArrayList<Fruit> fruitList = new ArrayList<>();

        for (Object json : jsonArray) {
            JSONObject next = (JSONObject) json;
            fruitList.add(addFruit(next));
        }

        return fruitList;
    }

    // MODIFIES: jg
    // EFFECTS:  parses jam from JSON object and returns the jam
    private Jam addJam(JSONObject jsonObject) {
        ArrayList<Fruit> flavours = addFruitList(jsonObject, "flavours");
        Jam jam;

        if (flavours.size() == 1) {
            jam = new Jam(flavours.get(0));
        } else if (flavours.size() == 2) {
            jam = new Jam(flavours.get(0), flavours.get(1));
        } else {
            jam = new Jam(flavours.get(0), flavours.get(1), flavours.get(2));
        }

        jam.setPrice(jsonObject.getDouble("price"));
        // no need to set default price as it never changes after initialization
        jam.setDaysMade(jsonObject.getInt("days made"));
        jam.setPromotion(jsonObject.getDouble("promo"));

        return jam;
    }

    // MODIFIES: jg
    // EFFECTS: parses fruit from JSON object and returns the fruit
    private Fruit addFruit(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Fruit fruit = new Fruit(name);

        fruit.setGrowingStatus(jsonObject.getBoolean("grow status"));
        fruit.setWateredStatus(jsonObject.getBoolean("watered status"));
        fruit.setName(jsonObject.getString("name"));
        fruit.setValue(jsonObject.getDouble("value"));
        fruit.setGrowTime(jsonObject.getInt("grow time"));
        fruit.setDaysGrown(jsonObject.getInt("days grown"));
        fruit.setQuantity(jsonObject.getInt("quantity"));

        return fruit;
    }

}