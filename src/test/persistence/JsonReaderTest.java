package persistence;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for Json Reader class 
// JSON implementation code structure credit from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() { 
        assertThrows(IOException.class, () -> new JsonReader("./data/testReaderEmptyClosets.json").read());
    }


    @Test
    void testReaderEmptyCloset() throws IOException {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCloset.json");
        MyLululemonJacketCloset myLululemonJacketCloset = reader.read();
        assertEquals("My Lululemon Jacket Closet", myLululemonJacketCloset.getName());
        assertEquals(0, myLululemonJacketCloset.getClosetSize());
    }


    @Test
    void testReaderGeneralCloset() throws IOException {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCloset.json");
        MyLululemonJacketCloset myLululemonJacketCloset = reader.read();
        assertEquals("My Lululemon Jacket Closet", myLululemonJacketCloset.getName());
        List<LululemonJacket> lululemonJackets = myLululemonJacketCloset.getLululemonJackets();
        assertEquals(3, lululemonJackets.size());
        checkLululemonJacket("Hot Red", "Nulu", "Hip Length", true, lululemonJackets.get(0));
        checkLululemonJacket("Navy", "Nulu", "Hip Length", false, lululemonJackets.get(1));
        checkLululemonJacket("Garnet", "Velvet", "Hip Length", true, lululemonJackets.get(2));
    }

}