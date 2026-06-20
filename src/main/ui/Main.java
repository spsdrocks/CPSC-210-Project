package ui;

import model.Event;
import model.EventLog;

import java.io.IOException;

// This class runs the app
public class Main {
    public static void main(String[] args) throws Exception {
        new JFrameApp();

        // try {
        //     new ConsoleApp();
        // } catch (IOException e) {
        //     System.out.println("Error: Incorrect filepath");
        // }
    }
}
