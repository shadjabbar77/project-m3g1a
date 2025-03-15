package persistence;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() { 
        JsonReader reader = new JsonReader("./data/testReaderEmptyClosets.json");
        assertThrows(IOException.class, () -> new JsonReader("./data/testReaderEmptyClosets.json").read());
    }


    @Test
    void testReaderEmptyCloset() throws IOException {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCloset.json");

            MyLululemonJacketCloset myLululemonJacketCloset = reader.read();
            assertEquals("My Lululemon Jacket Closet", myLululemonJacketCloset.getName());
            assertEquals(0, myLululemonJacketCloset.numLululemonJackets());
    }


    @Test
    void testReaderGeneralCloset() throws IOException {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCloset.json");
     
            MyLululemonJacketCloset myLululemonJacketCloset = reader.read();
            assertEquals("My Lululemon Jacket Closet", myLululemonJacketCloset.getName());
            List<LululemonJacket> lululemonJackets = myLululemonJacketCloset.getLululemonJackets();
            assertEquals(2, lululemonJackets.size());
            checkLululemonJacket("Hot Red", "Nulu", "Hip Length", lululemonJackets.get(0));
            checkLululemonJacket("Navy", "Nulu", "Hip Length", lululemonJackets.get(1));
    }

    
}