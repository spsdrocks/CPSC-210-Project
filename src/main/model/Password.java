package model;

// This is a password entry which holds a username/email, password, and info/website
public class Password {

    private String nameEmail;
    private String accountPassword;
    private String infoWebsite;

    // REQUIRES: nameEmail, accountPassword, infoWebsite are not empty strings
    // EFFECTS:  Sets the initial username/email, password, and info/website for entry
    public Password(String nameEmail, String accountPassword, String infoWebsite) {
        this.nameEmail = nameEmail;
        this.accountPassword = accountPassword;
        this.infoWebsite = infoWebsite;
    }

    public String getName() {
        return nameEmail;
    }

    public String getPassword() {
        return accountPassword;
    }

    public String getInfo() {
        return infoWebsite;
    }

    public void setName(String newName) {
        nameEmail = newName;

        EventLog.getInstance().logEvent(new Event("Changed password entry name."));
    }

    public void setPassword(String newPassword) {
        accountPassword = newPassword;

        EventLog.getInstance().logEvent(new Event("Changed password entry password."));
    }

    public void setInfo(String newInfo) {
        infoWebsite = newInfo;

        EventLog.getInstance().logEvent(new Event("Changed password entry info."));
    }

    // EFFECTS: Returns the username, password, and info in a printable form
    @Override
    public String toString() {
        return infoWebsite + " | User: " + nameEmail + " | Pass: " + accountPassword;
    }
}
