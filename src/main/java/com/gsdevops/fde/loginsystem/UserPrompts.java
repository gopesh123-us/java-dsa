package com.gsdevops.fde.loginsystem;

import java.util.Scanner;

public class UserPrompts {

    public static String[] promptForInput(Scanner scanner) {
        String[] userInputs = new String[2];
        System.out.println("Enter user name: ");
        String username = scanner.next();
        userInputs[0] = username;
        System.out.println("Enter password: ");
        String password = scanner.next();
        userInputs[1] = password;
        return userInputs;
    }
    
    public static Boolean promptForLoginAgain(Scanner scanner) {
        Boolean user_answer = false;
        System.out.println("Would you like to login again? (Y/N)");
        String response = scanner.next();
        if (response.toLowerCase().equals("yes") || response.toLowerCase().equals("y")) {
            user_answer = true;
        }
        return user_answer;
    }

}
