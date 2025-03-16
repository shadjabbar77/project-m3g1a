package persistence;


import model.LululemonJacket;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Unit tests JsonTest  
public class JsonTest {
    protected void checkLululemonJacket(String color, String fabric, String length, 
                      Boolean availabilityStatus, LululemonJacket lululemonJacket) {
        assertEquals(color, lululemonJacket.getColor());
        assertEquals(fabric, lululemonJacket.getFabric());
        assertEquals(length, lululemonJacket.getLength());
        assertEquals(availabilityStatus, lululemonJacket.getAvailabilityStatus());
    }
}
