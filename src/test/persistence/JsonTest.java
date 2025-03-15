package persistence;


import model.LululemonJacket;
import model.MyLululemonJacketCloset;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Unit tests JsonTest // TODO: check this 
public class JsonTest {
    protected void checkLululemonJacket(String color, String fabric, String length, LululemonJacket lululemonJacket) {
        assertEquals(color, lululemonJacket.getColor());
        assertEquals(fabric, lululemonJacket.getFabric());
        assertEquals(length, lululemonJacket.getLength());
    }
}
