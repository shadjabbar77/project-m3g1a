package model;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Unit tests for the lululemon jacket class
public class LululemonJacketTest {
    private LululemonJacket testLululemonJacket;

    @BeforeEach
    void runBefore() {
        testLululemonJacket = new LululemonJacket("Pomegranate", "Nulu", "Hip Length");
    }

    @Test
    void testConstructor() { 
        assertEquals("Pomegranate", testLululemonJacket.getColor());
        assertEquals("Nulu", testLululemonJacket.getFabric());
        assertEquals("Hip Length", testLululemonJacket.getLength());
        assertTrue(testLululemonJacket.getAvailabilityStatus());
    }

    @Test
    void testSetters() {
        testLululemonJacket.setColor("Hot Red"); 
        assertEquals("Hot Red", testLululemonJacket.getColor());
        testLululemonJacket.setFabric("Luon"); 
        assertEquals("Luon", testLululemonJacket.getFabric());
        testLululemonJacket.setLength("Waist Length"); 
        assertEquals("Waist Length", testLululemonJacket.getLength());
    }

    @Test
    void testGetters() {
        assertEquals("Pomegranate", testLululemonJacket.getColor());
        assertEquals("Nulu", testLululemonJacket.getFabric());
        assertEquals("Hip Length", testLululemonJacket.getLength());
        assertTrue(testLululemonJacket.getAvailabilityStatus());
    }

    @Test
    void testmarkAsAvailableToWear() {
        testLululemonJacket.markAsUnavailableToWear();
        assertFalse(testLululemonJacket.getAvailabilityStatus());

        testLululemonJacket.markAsAvailableToWear();
        assertTrue(testLululemonJacket.getAvailabilityStatus());
    }

    @Test
    void testmarkAsUnavailableToWear() {
        testLululemonJacket.markAsAvailableToWear();
        assertTrue(testLululemonJacket.getAvailabilityStatus());

        testLululemonJacket.markAsUnavailableToWear();
        assertFalse(testLululemonJacket.getAvailabilityStatus());
    }
}




