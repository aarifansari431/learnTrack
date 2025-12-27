package com.airtribe.learntrack;

import com.airtribe.learntrack.constant.MenuOptions;
import com.airtribe.learntrack.customExceptions.EntityNotFoundException;
import com.airtribe.learntrack.customExceptions.InvalidInputException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            runApplication(sc);
        }
    }

    private static void runApplication(Scanner sc) {
            try {
                MenuOptions.showMainMenu(sc);
            } catch (EntityNotFoundException enfe) {
                System.out.println(enfe.getMessage());
            } catch (InvalidInputException iie) {
                System.out.println(iie.getMessage());
                System.out.println("Please choose a correct option. ");
            }
    }
}
