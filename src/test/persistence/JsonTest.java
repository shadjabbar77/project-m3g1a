package persistence;


import model.LululemonJacket;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Unit tests JsonTest  
// JSON implementation code structure credit from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class JsonTest {
    protected void checkLululemonJacket(String color, String fabric, String length, 
                      Boolean availabilityStatus, LululemonJacket lululemonJacket) {
        assertEquals(color, lululemonJacket.getColor());
        assertEquals(fabric, lululemonJacket.getFabric());
        assertEquals(length, lululemonJacket.getLength());
        assertEquals(availabilityStatus, lululemonJacket.getAvailabilityStatus());
    }
}
