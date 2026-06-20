package model;

import java.util.List;
import java.util.ArrayList;

// This class holds all of the passwords and handles common operations
public class Data {

    private List<Password> passwordList;

    // EFFECTS: Creates an empty list of passwords
    public Data() {
        passwordList = new ArrayList<>();
    }

    public List<Password> getList() {
        EventLog.getInstance().logEvent(new Event("Retrieved password list."));

        return passwordList;
    }

    public Password getEntry(int desiredIndex) {
        return passwordList.get(desiredIndex);
    }

    // MODIFIES: this
    // EFFECTS:  Adds new password to the front of the list of passwords so new passwords appear fist
    public void addPassword(String nameEmail, String accountPassword, String infoWebsite) {
        passwordList.add(0, new Password(nameEmail, accountPassword, infoWebsite));

        EventLog.getInstance().logEvent(new Event("Added password entry."));
    }

    // REQUIRES: removalIndex >= 0 AND removalIndex < list length
    // MODIFIES: this
    // EFFECTS: Removes the password at the given index
    public void removePassword(int removalIndex) {
        passwordList.remove(removalIndex);

        EventLog.getInstance().logEvent(new Event("Removed password entry."));
    }

    // EFFECTS: Returns the list of passwords in String format
    public String toString() {
        String outputString = "";

        if (!passwordList.isEmpty()) {
            for (int i = 0; i < passwordList.size(); i++) {
                outputString += ((i + 1) + ". " + passwordList.get(i).toString() + "\r\n");
            }

        } else {
            return "No Passwords";
        }

        EventLog.getInstance().logEvent(new Event("Displayed password list."));

        return outputString;
    }
}
