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
// JSON implementation code structure credit from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class JsonReader {
    private String source;

    /*
     * EFFECTS: constructs reader to read from source file
     */
    public JsonReader(String source) {
        this.source = source;
    }

    /*
     * EFFECTS: reads MyLululemonJacketCloset from file and returns it;
     * throws IOException if error occurs while reading data from file
     */
    public MyLululemonJacketCloset read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseMyLululemonJacketCloset(jsonObject);
    }

    /*
     * EFFECTS: reads source file as string and returns it
     */
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    /*
     * EFFECTS: parses MyLululemonJacketCloset from JSON object and returns it
     */
    private MyLululemonJacketCloset parseMyLululemonJacketCloset(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        MyLululemonJacketCloset myLululemonJacketCloset = new MyLululemonJacketCloset(name);
        addLululemonJackets(myLululemonJacketCloset, jsonObject);
        return myLululemonJacketCloset;
    }

    /*
     * MODIFIES: myLululemonJacketCloset
     * EFFECTS: parses lululemon jackets from JSON object and adds them to
     * MyLululemonJacketCloset
     */
    private void addLululemonJackets(MyLululemonJacketCloset myLululemonJacketCloset, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("lululemonJackets");
        for (Object json : jsonArray) {
            JSONObject nextLululemonJacket = (JSONObject) json;
            addLululemonJacket(myLululemonJacketCloset, nextLululemonJacket);
        }
    }

    /*
     * MODIFIES: myLululemonJacketCloset
     * EFFECTS: parses lululemon jacket from JSON object and adds it to
     * MyLululemonJacketCloset
     */
    private void addLululemonJacket(MyLululemonJacketCloset myLululemonJacketCloset, JSONObject jsonObject) {
        String color = jsonObject.getString("color");
        String fabric = jsonObject.getString("fabric");
        String length = jsonObject.getString("length");
        LululemonJacket lululemonJacket = new LululemonJacket(color, fabric, length);

        if (jsonObject.has("availabilityStatus") && !jsonObject.getBoolean("availabilityStatus")) {
            lululemonJacket.setAvailabilityStatus(false);
        }
        myLululemonJacketCloset.addLululemonJacket(lululemonJacket);
    }
}
