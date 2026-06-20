package persistence;

import model.Data;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Paths;

// This class handles reading saved data from a JSON file
public class DataReader {

    private String filePath;
    private String currentName;
    private String currentPassword;
    private String currentInfo;
    
    // EFFECTS: Constructs data reader
    public DataReader(String filePath) {
        this.filePath = filePath;
    }

    // EFFECTS: Manages the steps of collecting the data
    public Data getData() throws IOException {
        List<String> fileData = readFile();

        return translateData(fileData);
    }

    // EFFECTS: Collects the file data as a List
    public List<String> readFile() throws IOException {
        List<String> fileData = new ArrayList<>();

        fileData = Files.readAllLines(Paths.get(filePath));

        return fileData;
    }

    // MODIFIES: Data
    // EFFECTS:  Creates Data objects out of the collected data
    public Data translateData(List<String> fileData) {
        Data outputData = new Data();

        if (fileData.size() == 5) {
            currentName = fileData.get(3);
            currentName = currentName.substring(13, currentName.length() - 1);

            currentPassword = fileData.get(2);
            currentPassword = currentPassword.substring(17, currentPassword.length() - 2);

            currentInfo = fileData.get(1);
            currentInfo = currentInfo.substring(13, currentInfo.length() - 2);

            outputData.addPassword(currentName, currentPassword, currentInfo);

        } else {
            for (int i = 2; i < fileData.size() - 4; i += 5) {
                currentName = fileData.get(i + 2);
                currentName = currentName.substring(17, currentName.length() - 1);

                currentPassword = fileData.get(i + 1);
                currentPassword = currentPassword.substring(21, currentPassword.length() - 2);

                currentInfo = fileData.get(i);
                currentInfo = currentInfo.substring(17, currentInfo.length() - 2);

                outputData.addPassword(currentName, currentPassword, currentInfo);
            }
        }

        return outputData;
    }
}
