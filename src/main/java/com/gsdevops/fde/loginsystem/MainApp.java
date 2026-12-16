package com.gsdevops.fde.loginsystem;

import java.util.Scanner;

public class MainApp {

    static String dbName = "admin";
    static String dbPassword = "1234abcde";
    static String validLoginUserMsg = "Login success! Valid User";
    static String invalidLoginUserMsg = "Login failed! Invalid User";
    static String greatYouTriedAgain = "Great! You tried again and it worked";
    static String accountBlocked = "Your account is BLOCKED!";

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {

                String[] userInputs = UserPrompts.promptForInput(scanner);
                Boolean result = BasicLoginProcess.initialCheck(userInputs[0], userInputs[1], dbName, dbPassword);
                if (result) {
                    System.out.println(validLoginUserMsg);
                    return;
                } else {
                    Boolean response = UserPrompts.promptForLoginAgain(scanner);
                    if (response) {
                        // all code here now - user says yes! I want to login
                        Boolean attempt_response = false;
                        for (int i = 0; i < 3; i++) {
                            System.out.println("Attempt no: " + (i + 2));
                            attempt_response = BasicLoginProcess.loginAttempts(scanner);
                            if (attempt_response) {
                                System.out.println(greatYouTriedAgain);
                                System.out.println(validLoginUserMsg);
                                return;
                            }
                        }
                        System.out.println("You tried again but it did not work out");
                        System.out.println(accountBlocked);

                        Boolean userResponse = ResetPasswordProcess.askIntialResetQuestion(scanner);
                        if (userResponse) {
                            System.out.println("Starting Password Reset Process");
                            boolean resetSuccessful = ResetPasswordProcess.resetPasswordProcess(scanner);
                            if (resetSuccessful) {
                                System.out.println("Please login with your new password.");
                                continue;
                            }
                        } else {
                            System.out.print("Sure! No issues if you don't want to reset your password. Good Bye!");
                            return;
                        }
                        // all code should end here
                    } else {
                        System.out.print("Sure! No issues if you don't want to login again. Good Bye");
                        return;
                    }
            }
        }
    }
}
    }



