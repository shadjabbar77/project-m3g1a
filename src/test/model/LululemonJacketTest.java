package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.AlreadyUnavailableException;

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
    void testToStringWithAvailableJacket() {
        LululemonJacket testJacket = new LululemonJacket("Hot Red", "Luon", "Hip Length");
        testJacket.setAvailabilityStatus(true);

        String result = testJacket.toString();

        assertEquals("Hot Red Luon Hip Length (Available)", result);
    }

    @Test 
    void testToStringWithUnvailableJacket() {
        LululemonJacket testJacket = new LululemonJacket("Hot Red", "Luon", "Hip Length");
        testJacket.setAvailabilityStatus(false);

        String result = testJacket.toString();

        assertEquals("Hot Red Luon Hip Length (Not Available)", result);
    }

    
    //@Override 
    //public String toString() {
   //     return color + " " + fabric + " " + length + (getAvailabilityStatus() ? " (Available)" : " (Not Available)");
   // }



    @Test
    void testMarkAsAvailableToWear() {
        testJacket.markAsUnavailableToWear();

        testJacket.markAsAvailableToWear();
        assertTrue(testJacket.getAvailabilityStatus());

    }

    @Test
    void testMarkAsUnavailableToWearIfWasAvailable() {
        testJacket.markAsAvailableToWear();
        assertTrue(testJacket.getAvailabilityStatus());

        testJacket.markAsUnavailableToWear();

    }

    @Test
    void testMarkAsUnavailableToWearIfWasNotAvailable() {
        testJacket.setAvailabilityStatus(false);
        assertFalse(testJacket.getAvailabilityStatus());

        assertThrows(AlreadyUnavailableException.class, () -> testJacket.markAsUnavailableToWear());
    }

}
