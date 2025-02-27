package persistence;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import model.Save;

// a writer that takes a JSON representation of save to file
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs a writer to write data onto the destination file
    public JsonWriter(String destination) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: starts the writer and throws FileNotFoundException if destination file
    //          cannot be used to write
    public void open() throws FileNotFoundException {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of save to file
    public void write(Save save) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        //stub
    }
}
