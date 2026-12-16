package com.gsdevops.fde.loginsystem;

import java.util.Scanner;

public class BasicLoginProcess {

    public static boolean initialCheck(String username, String password, String dbUsername, String dbPassword) {
        Boolean result = false;
        if (username.equals(dbUsername) && password.equals(dbPassword)) {
            result = true;
        }
        return result;
    }

    public static Boolean loginAttempts(Scanner scanner) {
        String[] userInputs = new String[2];
            userInputs = UserPrompts.promptForInput(scanner);
            return BasicLoginProcess.initialCheck(userInputs[0], userInputs[1], MainApp.dbName,
                    MainApp.dbPassword);
    }
}
