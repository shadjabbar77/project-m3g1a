package persistence;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for the Json Writer class
// JSON implementation code structure credit from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
class JsonWriterTest extends JsonTest {

    @Test 
    void testWriterInvalidFile() throws IOException {
        assertThrows(IOException.class, () -> new JsonWriter("./data/my\0illegal:fileName.json").open());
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
        assertEquals(0, myLululemonJacketCloset.getClosetSize());

    }
    
    @Test 
    void testWriterGeneralMyLululemonJacketCloset() throws IOException {
        MyLululemonJacketCloset myLululemonJacketCloset = new MyLululemonJacketCloset("My Lululemon Jacket Closet");
        LululemonJacket lululemonJacket1 = new LululemonJacket("Navy", "Luon", "Hip Length");
        lululemonJacket1.setAvailabilityStatus(false);
        LululemonJacket lululemonJacket2 = new LululemonJacket("Hot Red", "Nulu", "Hip Length");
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
        checkLululemonJacket("Navy", "Luon", "Hip Length", false, lululemonJackets.get(0));
        checkLululemonJacket("Hot Red", "Nulu", "Hip Length", true, lululemonJackets.get(1));
    }

}
