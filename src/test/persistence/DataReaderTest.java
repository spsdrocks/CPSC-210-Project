package persistence;

import model.Data;
import org.junit.jupiter.api.Test;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class DataReaderTest {

    private DataReader testingReader;
    private Data testingData;

    @Test
    void testReaderFalseFilePath() {
        testingReader = new DataReader("./data/falseFile.json");

        try {
            testingReader.getData();

            fail("Expected an IO exception");

        } catch (IOException e) {
            // Pass
        }
    }

    @Test
    void testReaderEmptyFile() {
        testingReader = new DataReader("./data/testingDataEmpty.json");

        try {
            testingData = testingReader.getData();
            
            assertEquals(0, testingData.getList().size());

        } catch (IOException e) {
            fail("Did not expect an IO exception");
        }
    }

    @Test
    void testReaderNormalFile() {
        testingReader = new DataReader("./data/testingDataNormal.json");

        try {
            testingData = testingReader.getData();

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
