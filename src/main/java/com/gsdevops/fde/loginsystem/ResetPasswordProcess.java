package com.gsdevops.fde.loginsystem;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ResetPasswordProcess {

    public static Boolean askIntialResetQuestion(Scanner scanner) {
        Boolean answer = false;
        System.out.println("Would you like to reset your password? (Y/N)");
        String userResponse = scanner.next().toLowerCase();
        if (userResponse.equals("y") || userResponse.equals("yes")) {
            answer = true;
        }

        return answer;
    }

    public static boolean validatePassword(String password) {
        String regex = "^(?=.*[a-zA-Z])(?=.*[0-9]).{9,}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }

    public static Boolean resetPasswordProcess(Scanner scanner) {
        System.out.print("Resetting your password now... \nOnly single attempt allowed.");
        System.out.println();
        System.out.println("Your password must be at least 9 digits with a combination of numbers and alphabets...\n");
        String[] responseArray = resetValidateSubProcess(scanner);
        if (responseArray[0].equals("true")) {
            String userPassword = responseArray[1];
            Boolean isMatching = resetConfirmPasswordMatchSubProcess(userPassword, scanner);
            if (isMatching) {
                MainApp.dbPassword = userPassword;
                System.out.println("Password successfully reset!");
                return true;
            } else {
                System.out.println("Sorry! Your password does not match");
            }
        } else {
            System.out.println("Your password is not reset.");
        }
        return false;
    }

    public static String[] resetValidateSubProcess(Scanner scanner) {
        String[] response = new String[2];
        System.out.println("Enter new password: ");
        String new_password = scanner.next();
        Boolean validated_password = validatePassword(new_password);
        if (validated_password) {
            response[0] = "true";
            response[1] = new_password;
            System.out.println("Your password is valid.");
        } else {
            response[0] = "false";
            response[1] = new_password;
            System.out.println("Your password is invalid");
        }

        return response;
    }

    public static Boolean resetConfirmPasswordMatchSubProcess(String userPassword, Scanner scanner) {
        Boolean isMatched = false;

        System.out.println("Enter new password again: ");
        String confirm_password = scanner.next();
        if (confirm_password.equals(userPassword)) {
            isMatched = true;
        }

        return isMatched;
    }
}
