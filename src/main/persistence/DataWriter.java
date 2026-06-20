package persistence;

import model.Data;
import model.Password;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.*;
import java.util.List;

// This class handles writing the current data to a JSON file
public class DataWriter {

    private String filePath;
    private PrintWriter printWriter;

    // EFFECTS: Constructs the data writer
    public DataWriter(String filePath) {
        this.filePath = filePath;
    }

    // EFFECTS: Manages the steps of writing to the file
    public void writeData(Data currentData) throws IOException {
        JSONObject jsonData = translateData(currentData);

        toFile(jsonData);
    }

    // EFFECTS: Translates the data into JSON format
    public JSONObject translateData(Data currentData) {
        JSONObject jsonData = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        JSONObject jsonDataInner;
        List<Password> rawData = currentData.getList();

        for (int i = rawData.size() - 1; i >= 0; i--) {
            jsonDataInner = new JSONObject();

            jsonDataInner.put("Info", rawData.get(i).getInfo());
            jsonDataInner.put("Password", rawData.get(i).getPassword());
            jsonDataInner.put("Name", rawData.get(i).getName());

            jsonArray.put(jsonDataInner);
        }

        jsonData.put("Entries", jsonArray);

        return jsonData;
    }

    // EFFECTS: Prints the translated data into the file
    public void toFile(JSONObject jsonData) throws IOException {
        openPrintWriter();
        printWriter.print(jsonData.toString(4));
        closePrintWriter();
    }

    // EFFECTS: Creates a print qriter instance
    public void openPrintWriter() throws IOException {
        printWriter = new PrintWriter(filePath);
    }

    // EFFECTS: Closes print writer instance
    public void closePrintWriter() {
        printWriter.close();
    }

}
