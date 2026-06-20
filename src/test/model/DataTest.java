package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataTest {

    private Data testingData;

    @BeforeEach
    void runBefore() {
        testingData = new Data();
    }

    @Test
    void testConstructor() {
        assertTrue(testingData.getList().size() == 0);
    }

    @Test
    void testAddPassword() {
        testingData.addPassword("Jeff", "Jeff123", "amazon.com");

        assertEquals("amazon.com | User: Jeff | Pass: Jeff123", testingData.getEntry(0).toString());
    }

    @Test
    void testAddMultiplePassword() {
        testingData.addPassword("Jeff", "Jeff123", "amazon.com");
        testingData.addPassword("John", "John456", "google.com");

        assertEquals("google.com | User: John | Pass: John456", testingData.getEntry(0).toString());
        assertEquals("amazon.com | User: Jeff | Pass: Jeff123", testingData.getEntry(1).toString());
    }

    @Test
    void testRemovePassword() {
        testingData.addPassword("Jeff", "Jeff123", "amazon.com");
        
        testingData.removePassword(0);

        assertTrue(testingData.getList().size() == 0);
    }

    @Test
    void testRemoveMultiplePassword() {
        testingData.addPassword("Jeff", "Jeff123", "amazon.com");
        testingData.addPassword("John", "John456", "google.com");
        testingData.addPassword("Joey", "Joey789", "github.com");

        testingData.removePassword(1);

        assertEquals("github.com | User: Joey | Pass: Joey789", testingData.getEntry(0).toString());
        assertEquals("amazon.com | User: Jeff | Pass: Jeff123", testingData.getEntry(1).toString());

        testingData.removePassword(0);

        assertEquals("amazon.com | User: Jeff | Pass: Jeff123", testingData.getEntry(0).toString());
    }

    @Test
    void testToString() {
        testingData.addPassword("Jeff", "Jeff123", "amazon.com");
        testingData.addPassword("John", "John456", "google.com");

        assertEquals("1. google.com | User: John | Pass: John456\r\n2. amazon.com | User: Jeff | Pass: Jeff123\r\n", 
                     testingData.toString());
    }

    @Test
    void testToStringEmpty() {
        assertEquals("No Passwords", testingData.toString());
    }
}
