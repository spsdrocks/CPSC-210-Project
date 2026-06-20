package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordTest {

    private Password testingPassword;

    @BeforeEach
    void runBefore() {
        testingPassword = new Password("Jeff", "Jeff123", "amazon.com");
    }

    @Test
    void testConstructor() {
        assertEquals("Jeff", testingPassword.getName());
        assertEquals("Jeff123", testingPassword.getPassword());
        assertEquals("amazon.com", testingPassword.getInfo());
    }

    @Test
    void testToString() {
        assertEquals("amazon.com | User: Jeff | Pass: Jeff123", testingPassword.toString());
    }

    @Test
    void setterTest() {
        testingPassword.setName("John");
        testingPassword.setPassword("John456");
        testingPassword.setInfo("google.com");

        assertEquals("google.com | User: John | Pass: John456", testingPassword.toString());
    }
}
