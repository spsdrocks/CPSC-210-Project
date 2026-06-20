package ui;

import model.*;
import persistence.*;
import java.util.Scanner;
import java.io.IOException;

// This class runs the console UI of the app
public class ConsoleApp {

    static final String filePath = "./data/userData.json";

    Scanner userInput;
    String userSelection;
    Data userData;
    int integerSelection;
    DataReader fileReader;
    DataWriter fileWriter;

    // EFFECTS: Runs the console version of the app
    public ConsoleApp() throws IOException {
        introPage();
    }

    // MODIFIES: this
    // EFFECTS:  Welcomes the user and prompts to load data
    private void introPage() throws IOException {
        initializeFields();

        System.out.println("WELCOME TO PASSECURE\r\n");
        System.out.println("1. Load Passwords");
        System.out.println("2. Start Fresh (Will Delete Old Data)");
        System.out.print("Please Choose An Option: ");

        while (userSelection.equals("")) {
            userSelection = userInput.nextLine().toLowerCase();

            switch (userSelection) {
                case "1":
                case "load":
                    userData = fileReader.getData();
                    break;

                case "2":
                case "new":
                    continue;
            
                default:
                    userSelection = "";
                    System.out.println("Please Select Again");
            }
        }

        runApp();
    }
    
    // MODIFIES: this
    // EFFECTS:  Runs the app with initial UI
    private void runApp() throws IOException {
        userSelection = "";

        while (!userSelection.equals("5")) {
            mainMenu();

            System.out.print("Select An Option: ");

            userSelection = userInput.nextLine().toLowerCase();

            runAppSelection();
        }

        exitPage();
    }

    // MODIFIES: this
    // EFFECTS:  Handles user selection for main menu
    @SuppressWarnings("methodlength")
    private void runAppSelection() {
        switch (userSelection) {
            case "1":
            case "view":
            case "show":
                viewPasswords();
                break;
            
            case "2":
            case "add":
            case "new":
                newPassword();
                break;

            case "3":
            case "edit":
            case "change":
                editEntry();
                break;

            case "4":
            case "remove":
            case "delete":
                removePassword();
                break;

            case "5":
            case "quit":
            case "stop":
                userSelection = "5";
                break;
        
            default:
                System.out.println("Please Choose Again");
                break;
        }
    }

    // MODIFIES: this
    // EFFECTS:  Sets initial values for fields
    private void initializeFields() {
        userInput = new Scanner(System.in);
        userSelection = "";
        userData = new Data();
        integerSelection = 0;
        fileReader = new DataReader(filePath);
    }

    // EFFECTS:  Opens main menu and handles user choice
    private void mainMenu() {
        System.out.println("--------------------");
        System.out.println("1. View Passwords");
        System.out.println("2. Add Password");
        System.out.println("3. Edit Password");
        System.out.println("4. Remove Password");
        System.out.println("5. Quit");
        System.out.println("--------------------");
    }

    // MODIFIES: this
    // EFFECTS:  Displays passwords
    private void viewPasswords() {
        userSelection = "Stay Here";

        System.out.println("--------------------");
        System.out.println(userData.toString());
        System.out.println("--------------------");
        
        System.out.print("Type Anything To Go Back: ");

        while (userSelection.equals("Stay Here")) {
            userSelection = userInput.nextLine();
        }

    }

    // MODIFIES: this
    // EFFECTS:  Adds new password
    private void newPassword() {
        String newEmail;
        String newPassword;
        String newInfo;

        System.out.println("--------------------");
        System.out.println("Adding New Password");
        System.out.print("Enter Website Name Or Address: ");
        newInfo = userInput.nextLine();

        System.out.print("Enter Username Or Email: ");
        newEmail = userInput.nextLine();

        System.out.print("Enter Password: ");
        newPassword = userInput.nextLine();

        userData.addPassword(newEmail, newPassword, newInfo);

        System.out.println("Your New Entry Is As Follows: ");
        System.out.println(userData.getEntry(0).toString());
    }

    // MODIFIES: this
    // EFFECTS:  Changes value(s) of existing password
    private void editEntry() {
        integerSelection = 0;
        userSelection = "";

        System.out.println("--------------------");
        System.out.println("Editing Existing Password");

        System.out.println("--------------------");
        System.out.println(userData.toString());
        System.out.println("--------------------");

        while ((integerSelection == 0) || (integerSelection > userData.getList().size())) {
            System.out.print("Select The Number You Want To Edit: ");
            integerSelection = userInput.nextInt();
        }

        System.out.println("The Following Entry Will Be Edited: ");
        System.out.println(userData.getEntry(integerSelection - 1).toString());

        while (!userSelection.equals("3")) {
            editMenu();

            System.out.print("Select What You Want To Edit: ");

            userSelection = userInput.nextLine().toLowerCase();

            editEntrySelection();
        }
    }

    // MODIFIES: this
    // EFFECTS:  Handles user selection for edit menu
    private void editEntrySelection() {
        switch (userSelection) {
            case "1":
            case "username":
            case "email":
                editEmail();
                break;
        
            case "2":
            case "password":
            case "pass":
                editPassword();
                break;

            case "3":
            case "quit":
            case "exit":
                userSelection = "3";
                break;

            default:
                System.out.println("Please Choose Again");
                break;
        }
    }

    // EFFECTS: Displays the options for the edit method
    private void editMenu() {
        System.out.println("--------------------");
        System.out.println("1. Change Username/Email");
        System.out.println("2. Change Password");
        System.out.println("3. Quit");
        System.out.println("--------------------");
    }

    // MODIFIES: this
    // EFFECTS:  Changes email/username
    private void editEmail() {
        userSelection = "";

        System.out.print("Enter Your New Email Or Username: ");
        userSelection = userInput.nextLine();

        System.out.println("Your New Username/Email Is: " + userSelection);

        userData.getEntry(integerSelection - 1).setName(userSelection);
    }

    // MODIFIES: this
    // EFFECTS:  Changes password
    private void editPassword() {
        userSelection = "";

        System.out.print("Enter Your New Password: ");
        userSelection = userInput.nextLine();

        System.out.println("Your New Password Is: " + userSelection);

        userData.getEntry(integerSelection - 1).setPassword(userSelection);
    }

    // MODIFIES: this
    // EFFECTS:  Removes existing password
    private void removePassword() {
        integerSelection = 0;

        System.out.println("--------------------");
        System.out.println("Removing Existing Password");

        System.out.println("--------------------");
        System.out.println(userData.toString());
        System.out.println("--------------------");

        while ((integerSelection == 0) || (integerSelection > userData.getList().size())) {
            System.out.print("Select The Number You Want To Remove: ");
            integerSelection = userInput.nextInt();
        }

        System.out.println("The Following Entry Was Removed: ");
        System.out.println(userData.getEntry(integerSelection - 1).toString());

        userData.removePassword(integerSelection - 1);
    }

    // MODIFIES: this
    // EFFECTS:  Prompts the user to save their data upon app exit
    private void exitPage() throws IOException {
        userSelection = "";
        fileWriter = new DataWriter(filePath);

        System.out.println("Would You Like To Save Your Data?");

        while (userSelection.equals("")) {
            userSelection = userInput.nextLine().toLowerCase();

            switch (userSelection) {
                case "yes":
                case "y":
                case "1":
                    fileWriter.writeData(userData);
                    break;

                case "no":
                case "n":
                case "2":
                    continue;
            
                default:
                    System.out.println("Please Choose Again");
                    userSelection = "";
                    break;
            }
        }
    }
}
