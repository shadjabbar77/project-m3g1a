package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.EmptyClosetException;

// Unit tests for the my lululemon jackets closet class
public class MyLululemonJacketsClosetTest {
    private MyLululemonJacketsCloset testCloset;
    private LululemonJacket testLululemonJacket;

    @BeforeEach
    void runBefore() {
        testCloset = new MyLululemonJacketsCloset();
        testLululemonJacket = new LululemonJacket("Hot Red", "Luon", "Waist Length");
    
    }

    @Test
    void testConstructor() {
       assertEquals(0, testCloset.getClosetSize());
    }  

    @Test
    void testAddLululemonJacket() {
        assertEquals(0, testCloset.getClosetSize());

        testCloset.addLululemonJacket(testLululemonJacket);

        assertEquals(1, testCloset.getClosetSize());
        assertTrue(testCloset.viewLululemonJackets().contains(testLululemonJacket)); 

    }

    @Test
    void testViewLululemonJacketsNotEmpty() {
        testCloset.addLululemonJacket(testLululemonJacket); 
        ArrayList<LululemonJacket> lululemonJackets = testCloset.viewLululemonJackets();

        assertNotNull(lululemonJackets);
        assertFalse(lululemonJackets.isEmpty());
        assertEquals(1, lululemonJackets.size()); 
        assertEquals("Hot Red", lululemonJackets.get(0).getColor()); 
        assertEquals("Luon", lululemonJackets.get(0).getFabric()); 
        assertEquals("Waist Length", lululemonJackets.get(0).getLength()); 
        assertTrue(lululemonJackets.get(0).getAvailabilityStatus()); 
    }

    @Test
    void testViewLululemonJacketsEmpty() {
        EmptyClosetException exception = assertThrows(EmptyClosetException.class, () ->  testCloset.viewLululemonJackets());
        assertEquals("The closet is empty!", exception.getMessage());
    }

    @Test
    void testRemoveLululemonJacket() {
        testCloset.addLululemonJacket(testLululemonJacket);
        testCloset.addLululemonJacket(testLululemonJacket);
        testCloset.addLululemonJacket(testLululemonJacket);

        assertEquals(3, testCloset.getClosetSize());

        testCloset.removeLululemonJacket(testLululemonJacket);
        assertEquals(2, testCloset.getClosetSize());
        assertTrue(testCloset.viewLululemonJackets().contains(testLululemonJacket)); 

        testCloset.removeLululemonJacket(testLululemonJacket);
        assertEquals(1, testCloset.getClosetSize());
        assertTrue(testCloset.viewLululemonJackets().contains(testLululemonJacket)); 
        
    }

    @Test
    void testGetter() {
        assertEquals(0, testCloset.getClosetSize());
        testCloset.addLululemonJacket(testLululemonJacket);
        assertEquals(1, testCloset.getClosetSize());
        testCloset.addLululemonJacket(testLululemonJacket);
        assertEquals(2, testCloset.getClosetSize());
        testCloset.removeLululemonJacket(testLululemonJacket); 
        assertEquals(1, testCloset.getClosetSize());
        
    }
    

}
