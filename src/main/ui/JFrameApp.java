package ui;

import model.*;
import persistence.*;
import java.io.*;
import javax.swing.*;
import java.util.List;

// This class runs the JFrame UI of the app
public class JFrameApp {

    static final String filePath = "./data/userData.json";

    JFrame appFrame;
    Data userData;
    DataReader fileReader;
    DataWriter fileWriter;

    // EFFECTS: Runs the JFrame version of the app
    public JFrameApp() {
        initializeFields();
        introPage();
    }

    // MODIFIES: this
    // EFFECTS:  Welcomes the user and prompts to load data
    private void introPage() {
        appFrame = new JFrame("Passecure");
        JButton loadButton = new JButton("Load Passwords");
        JButton freshButton = new JButton("Start Fresh");
        ImageIcon welcomeImage = new ImageIcon("./lib/welcome.png");
        JLabel imageContainer = new JLabel(welcomeImage, JLabel.CENTER);

        loadButton.setBounds(50, 100, 200, 30);
        freshButton.setBounds(300, 100, 200, 30);
        imageContainer.setBounds(50, 150, 450, 281);

        loadButton.addActionListener(e -> {
            loadData();
        });

        freshButton.addActionListener(e -> {
            homePage();
        });

        appFrame.add(loadButton);
        appFrame.add(freshButton);
        appFrame.add(imageContainer);
        appFrame.setSize(600, 500);
        appFrame.setLayout(null);
        appFrame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS:  Sets initial values for fields
    private void initializeFields() {
        userData = new Data();
        fileReader = new DataReader(filePath);
        fileWriter = new DataWriter(filePath);
    }

    // MODIFIES: this
    // EFFECTS:  Loads user data from file
    private void loadData() {
        try {
            userData = fileReader.getData();
            appFrame.setVisible(false);
            homePage();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(appFrame, 
                                    "Error: Incorrect filepath", 
                                    "Error", 
                                    JOptionPane.ERROR_MESSAGE);
        }   
    }

    // MODIFIES: this
    // EFFECTS:  Runs the home page of the app
    @SuppressWarnings("methodlength")
    private void homePage() {
        appFrame.setVisible(false);
        appFrame = new JFrame("Passecure");

        JButton viewButton = new JButton("View Passwords");
        JButton addButton = new JButton("Add Password");
        JButton deleteButton = new JButton("Remove Password");
        JButton editButton = new JButton("Edit Password");
        JButton exitButton = new JButton("Exit");

        viewButton.setBounds(50, 100, 200, 30);
        addButton.setBounds(300, 100, 200, 30);
        deleteButton.setBounds(50, 200, 200, 30);
        editButton.setBounds(300, 200, 200, 30);
        exitButton.setBounds(200, 300, 150, 30);

        viewButton.addActionListener(e -> {
            viewPasswords();
        });
        addButton.addActionListener(e -> {
            addPassword();
        });
        deleteButton.addActionListener(e -> {
            removePassword();
        });
        editButton.addActionListener(e -> {
            editPassword();
        });
        exitButton.addActionListener(e -> {
            exitPage();
        });

        appFrame.add(viewButton);
        appFrame.add(addButton);
        appFrame.add(deleteButton);
        appFrame.add(editButton);
        appFrame.add(exitButton);
        appFrame.setSize(600, 500);
        appFrame.setLayout(null);
        appFrame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: Displays the passwords
    public void viewPasswords() {
        appFrame.setVisible(false);
        appFrame = new JFrame("View Passwords");

        JTextArea passwordViewer = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(passwordViewer);
        JButton backButton = new JButton("Back");

        scrollPane.setBounds(50, 50, 500, 350);
        backButton.setBounds(250, 410, 100, 30);
        
        for (Password currentPassword : userData.getList()) {
            passwordViewer.append(currentPassword.toString() + "\n");
        }
        
        backButton.addActionListener(e -> {
            homePage();
        });

        passwordViewer.setEditable(false);

        appFrame.add(scrollPane);
        appFrame.add(backButton);
        appFrame.setSize(600, 500);
        appFrame.setLayout(null);
        appFrame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: Opens the add password page
    @SuppressWarnings("methodlength")
    public void addPassword() {
        appFrame.setVisible(false);
        appFrame = new JFrame("Add Password");

        JTextField emailField = new JTextField();
        JTextField passwordField = new JTextField();
        JTextField infoField = new JTextField();
        JButton saveButton = new JButton("Save");
        JButton backButton = new JButton("Back");

        emailField.setBounds(50, 150, 500, 30);
        passwordField.setBounds(50, 200, 500, 30);
        infoField.setBounds(50, 250, 500, 30);
        saveButton.setBounds(200, 300, 100, 30);
        backButton.setBounds(320, 300, 100, 30);

        saveButton.addActionListener(e -> {
            userData.addPassword(emailField.getText(), passwordField.getText(), infoField.getText());

            homePage();
        });
        backButton.addActionListener(e -> {
            homePage();
        });

        appFrame.add(emailField);
        appFrame.add(passwordField);
        appFrame.add(infoField);
        appFrame.add(saveButton);
        appFrame.add(backButton);
        appFrame.setSize(600, 500);
        appFrame.setLayout(null);
        appFrame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: Opens the remove password page
    @SuppressWarnings("methodlength")
    public void removePassword() {
        appFrame.setVisible(false);
        appFrame = new JFrame("Remove Password");

        JTextArea passwordViewer = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(passwordViewer);
        JButton deleteButton = new JButton("Delete Password");
        JButton backButton = new JButton("Back");
        List<Password> currentPasswords = userData.getList();

        scrollPane.setBounds(50, 50, 500, 350);
        deleteButton.setBounds(150, 410, 150, 30);
        backButton.setBounds(320, 410, 100, 30);

        for (int i = 0; i < currentPasswords.size(); i++) {
            passwordViewer.append(i + 1 + ". " + currentPasswords.get(i).toString() + "\n");
        }

        deleteButton.addActionListener(e -> {
            int indexToRemove = Integer.parseInt(JOptionPane.showInputDialog(appFrame, 
                                                                     "Enter the number of the password to remove:")) 
                                - 1;

            if (indexToRemove >= 0 && indexToRemove < currentPasswords.size()) {
                userData.removePassword(indexToRemove);
                appFrame.setVisible(false);
                homePage();
            } else {
                JOptionPane.showMessageDialog(appFrame, "Invalid selection", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        backButton.addActionListener(e -> {
            homePage();
        });

        passwordViewer.setEditable(false);

        appFrame.add(scrollPane);
        appFrame.add(deleteButton);
        appFrame.add(backButton);
        appFrame.setSize(600, 500);
        appFrame.setLayout(null);
        appFrame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS:  Changes the password of an existing entry
    @SuppressWarnings("methodlength")
    public void editPassword() {
        appFrame.setVisible(false);
        appFrame = new JFrame("Edit Password");
        
        JTextArea passwordViewer = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(passwordViewer);
        JButton editButton = new JButton("Edit Password");
        JButton backButton = new JButton("Back");
        List<Password> currentPasswords = userData.getList();

        scrollPane.setBounds(50, 50, 500, 350);
        editButton.setBounds(150, 410, 150, 30);
        backButton.setBounds(320, 410, 100, 30);

        for (int i = 0; i < currentPasswords.size(); i++) {
            passwordViewer.append(i + 1 + ". " + currentPasswords.get(i).toString() + "\n");
        }

        editButton.addActionListener(e -> {
            int indexToRemove = Integer.parseInt(JOptionPane.showInputDialog(appFrame, 
                                                                     "Enter the number of the password to remove:")) 
                                - 1;

            if (indexToRemove >= 0 && indexToRemove < currentPasswords.size()) {
                editChoice(currentPasswords.get(indexToRemove));
            } else {
                JOptionPane.showMessageDialog(appFrame, "Invalid selection", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        backButton.addActionListener(e -> {
            homePage();
        });

        passwordViewer.setEditable(false);

        appFrame.add(scrollPane);
        appFrame.add(editButton);
        appFrame.add(backButton);
        appFrame.setSize(600, 500);
        appFrame.setLayout(null);
        appFrame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS:  Opens the edit choice page for a specific password
    public void editChoice(Password currentPassword) {
        appFrame.setVisible(false);
        appFrame = new JFrame("Edit Password - " + currentPassword.getInfo());

        JTextField emailField = new JTextField(currentPassword.getName());
        JTextField passwordField = new JTextField(currentPassword.getPassword());
        JButton saveButton = new JButton("Save Changes");
        JButton backButton = new JButton("Back");

        emailField.setBounds(50, 150, 500, 30);
        passwordField.setBounds(50, 200, 500, 30);
        saveButton.setBounds(200, 300, 150, 30);   
        backButton.setBounds(370, 300, 100, 30);

        saveButton.addActionListener(e -> {
            saveEdit(currentPassword, emailField, passwordField);
        });
        backButton.addActionListener(e -> {
            homePage();
        });

        appFrame.add(emailField);
        appFrame.add(passwordField);
        appFrame.add(saveButton);
        appFrame.add(backButton);
        appFrame.setSize(600, 500);
        appFrame.setLayout(null);
        appFrame.setVisible(true);
    }

    // MODIFIES: this, Password
    // EFFECTS:  Saves the edited password information
    private void saveEdit(Password currentPassword, JTextField emailField, JTextField passwordField) {
        currentPassword.setName(emailField.getText());
        currentPassword.setPassword(passwordField.getText());

        homePage();
    }

    // MODIFIES: this
    // EFFECTS: Prompts the user to save their data upon app exit
    public void exitPage() {
        int response = JOptionPane.showConfirmDialog(appFrame, 
                                             "Would You Like To Save Your Data?", 
                                             "Exit Confirmation", 
                                             JOptionPane.YES_NO_OPTION);

        if (response == JOptionPane.YES_OPTION) {
            try {
                fileWriter.writeData(userData);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(appFrame, "Error saving data", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        for (Event e : EventLog.getInstance()) {
            System.out.println(e);
        }

        appFrame.dispose();
    }
}
