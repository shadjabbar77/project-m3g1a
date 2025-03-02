package model;


import static org.junit.jupiter.api.Assertions.*;
import exceptions.WashJacketException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Unit tests for the lululemon jacket class
public class LululemonJacketTest {
    private LululemonJacket testJacket;

    @BeforeEach
    void runBefore() {
        testJacket = new LululemonJacket("Pomegranate", "Nulu", "Hip Length");
    }

    @Test
    void testConstructor() { 
        assertEquals("Pomegranate", testJacket.getColor());
        assertEquals("Nulu", testJacket.getFabric());
        assertEquals("Hip Length", testJacket.getLength());
        assertTrue(testJacket.getAvailabilityStatus());
    }

    @Test
    void testSetters() {
        testJacket.setColor("Hot Red"); 
        assertEquals("Hot Red", testJacket.getColor());
        testJacket.setFabric("Luon"); 
        assertEquals("Luon", testJacket.getFabric());
        testJacket.setLength("Waist Length"); 
        assertEquals("Waist Length", testJacket.getLength());
    }

    @Test
    void testGetters() {
        assertEquals("Pomegranate", testJacket.getColor());
        assertEquals("Nulu", testJacket.getFabric());
        assertEquals("Hip Length", testJacket.getLength());
        assertTrue(testJacket.getAvailabilityStatus());
    }

    @Test
    void testMarkAsAvailableToWear() {
        WashJacketException exception = assertThrows(WashJacketException.class, () -> testJacket.markAsUnavailableToWear());
        assertEquals("Jacket is unavailable to wear! Wash Jacket :(", exception.getMessage());
       // assertFalse(testLululemonJacket.getAvailabilityStatus());

        testJacket.markAsAvailableToWear();
        assertTrue(testJacket.getAvailabilityStatus());

    }

    @Test
    void testMarkAsUnavailableToWearIfWasAvailable() {
        testJacket.markAsAvailableToWear();
        assertTrue(testJacket.getAvailabilityStatus());

        WashJacketException exception = assertThrows(WashJacketException.class, () -> testJacket.markAsUnavailableToWear());
        assertEquals("Jacket is unavailable to wear! Wash Jacket :(", exception.getMessage());

    }

    @Test
    void testMarkAsUnavailableToWearIfWasNotAvailable() {
        testJacket.setAvailabilityStatus(false);
        assertFalse(testJacket.getAvailabilityStatus());

        testJacket.markAsUnavailableToWear();
        assertFalse(testJacket.getAvailabilityStatus());
    }

}




