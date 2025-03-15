package persistence;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads MyLululemonJacketCloset from JSON data stored in file
public class JsonReader {
    

    /*
     * EFFECTS: constructs reader to read from source file
     */
    public JsonReader (String source) {
        // stub
    }

    /*
     * EFFECTS: reads MyLululemonJacketCloset from file and returns it;
     * throws IOException if error occurs while reading data from file
     */
    public MyLululemonJacketCloset read() throws IOException {
       // stub
    }

    /*
     * EFFECTS: reads source file as string and returns it
     */
    private String readFile(String source) throws IOException {
        // stub
    }

    /*
     * EFFECTS: parses MyLululemonJacketCloset from JSON object and returns it
     */
    private MyLululemonJacketCloset parseMyLululemonJacketCloset(JSONObject jsonObject) {
        // stub
    }

    /*
     * MODIFIES: myLululemonJacketCloset
     * EFFECTS: parses lululemon jackets from JSON object and adds them to MyLululemonJacketCloset
     */
    private void addLululemonJackets(MyLululemonJacketCloset myLululemonJacketCloset, JSONObject jsonObject) {
        // stub
    }

    /*
     * MODIFIES: myLululemonJacketCloset
     * EFFECTS: parses lululemon jacket from JSON object and adds it to MyLululemonJacketCloset
     */
    private void addLululemonJacket(MyLululemonJacketCloset myLululemonJacketCloset, JSONObject jsonObject) {
       // stub
    }
   
    private void addThingy(WorkRoom wr, JSONObject jsonObject) {
       // stub
    }

    

}
