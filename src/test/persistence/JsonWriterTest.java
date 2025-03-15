package persistence;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for the Json Writer class
class JsonWriterTest extends JsonTest {

    @Test 
    void testWriterInvalidFile() throws IOException {
            MyLululemonJacketCloset myLululemonJacketCloset = new MyLululemonJacketCloset("My Lululemon Jacket Closet");
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            assertThrows(IOException.class, () -> new JsonWriter("./data/my\0illegal:fileName.json").read());
    }


    
    @Test 
    void testWriterEmptyMyLululemonJacketCloset() throws IOException {
            MyLululemonJacketCloset myLululemonJacketCloset = new MyLululemonJacketCloset("My Lululemon Jacket Closet");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyMyLululemonJacketCloset.json");
            writer.open();
            writer.write(myLululemonJacketCloset);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyMyLululemonJacketCloset.json");
            myLululemonJacketCloset = reader.read();
            assertEquals(0, myLululemonJacketCloset.numLululemonJackets());

    }
    
    @Test 
    void testWriterGeneralMyLululemonJacketCloset() throws IOException {
            MyLululemonJacketCloset myLululemonJacketCloset = new MyLululemonJacketCloset("My Lululemon Jacket Closet");
            LululemonJacket lululemonJacket1 = new LululemonJacket("Pomegranate", "Luon", "Hip Length");
            lululemonJacket1.setAvailabilityStatus(false);
            LululemonJacket lululemonJacket2 = new LululemonJacket("Hot Red", "Luon", "Hip Length");
            myLululemonJacketCloset.addLululemonJacket(lululemonJacket1);
            myLululemonJacketCloset.addLululemonJacket(lululemonJacket2);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralMyLululemonJacketCloset.json");
            writer.open();
            writer.write(myLululemonJacketCloset);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralMyLululemonJacketCloset.json");
            myLululemonJacketCloset = reader.read();
            ArrayList<LululemonJacket> lululemonJackets = myLululemonJacketCloset.viewLululemonJackets();
            assertEquals(2, lululemonJackets.size());
            checkLululemonJacket("Navy", "Luon", "Hip Length", lululemonJackets.get(0));
            checkLululemonJacket("Hot Red", "Nulu", "Hip Length", lululemonJackets.get(1));
    }

}
