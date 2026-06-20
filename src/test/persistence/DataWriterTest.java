package persistence;

import model.Data;
import org.junit.jupiter.api.Test;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class DataWriterTest {

    private DataWriter testingWriter;
    private DataReader testingReader;
    private Data testingData;

    @Test
    void testWriterFalseFilePath() {
        testingWriter = new DataWriter("./data/invalid\r\n.json");

        try {
            testingWriter.openPrintWriter();

            fail("Expected an IO exception");

        } catch (IOException e) {
            // Pass
        }
    }

    @Test
    void testWriteNoPasswords() {
        testingData = new Data();
        testingWriter = new DataWriter("./data/testingDataEmpty.json");
        testingReader = new DataReader("./data/testingDataEmpty.json");

        try {
            testingWriter.writeData(testingData);

            testingData = testingReader.getData();

            assertEquals(0, testingData.getList().size());

        } catch (IOException e) {
            fail("Did not expect an IO exception");
        }
    }

    @Test
    void testWriteMultiplePasswords() {
        testingData = new Data();
        testingWriter = new DataWriter("./data/testingDataWrite.json");
        testingReader = new DataReader("./data/testingDataWrite.json");

        testingData.addPassword("John", "John123", "amazon.ca");
        testingData.addPassword("Jeff", "Jeff456", "microsoft.com");

        try {
            testingWriter.writeData(testingData);

            testingData = testingReader.getData();

            assertEquals(2, testingData.getList().size());

            assertEquals("John", testingData.getEntry(1).getName());
            assertEquals("John123", testingData.getEntry(1).getPassword());
            assertEquals("amazon.ca", testingData.getEntry(1).getInfo());

            assertEquals("Jeff", testingData.getEntry(0).getName());
            assertEquals("Jeff456", testingData.getEntry(0).getPassword());
            assertEquals("microsoft.com", testingData.getEntry(0).getInfo());

        } catch (IOException e) {
            fail("Did not expect an IO exception");
        }
    }
}
