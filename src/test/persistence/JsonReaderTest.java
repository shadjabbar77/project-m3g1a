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
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            MyLululemonJacketCloset myLululemonJacketCloset = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyCloset() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyWorkRoom.json");
        try {
            MyLululemonJacketCloset myLululemonJacketCloset = reader.read();
            assertEquals("My Lululemon Jacket Closet", myLululemonJacketCloset.getName());
            assertEquals(0, myLululemonJacketCloset.numLululemonJackets());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralCloset() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralWorkRoom.json");
        try {
            MyLululemonJacketCloset myLululemonJacketCloset = reader.read();
            assertEquals("My Lululemon Jacket Closet", myLululemonJacketCloset.getName());
            List<LululemonJacket> lululemonJackets = myLululemonJacketCloset.getLululemonJackets();
            assertEquals(2, lululemonJackets.size());
            checkLululemonJacket("Hot Red", "Nulu", "Hip Length", lululemonJackets.get(0));
            checkLululemonJacket("Navy", "Nulu", "Hip Length", lululemonJackets.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}