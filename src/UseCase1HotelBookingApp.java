package com.bookmystay.app;

/**
 * UseCase1HotelBookingApp
 *
 * Entry point of the Book My Stay Hotel Booking System.
 * This program demonstrates the basic structure of a Java application,
 * including the main method, console output, and application flow.
 *
 * It prints a welcome message along with application details.
 *
 * @author YourName
 * @version 1.0
 */
public class UseCase1HotelBookingApp {

    // Application constants
    private static final String APP_NAME = "Book My Stay";
    private static final String VERSION = "1.0";

    /**
     * Main method - starting point of the application
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        printWelcomeMessage();
        printAppStatus();
        exitApplication();
    }

    /**
     * Prints the welcome banner
     */
    private static void printWelcomeMessage() {
        System.out.println("====================================");
        System.out.println(" Welcome to " + APP_NAME + " ");
        System.out.println(" Hotel Booking System v" + VERSION);
        System.out.println("====================================");
    }

    /**
     * Prints application start status
     */
    private static void printAppStatus() {
        System.out.println("Application started successfully!");
    }

    /**
     * Handles application termination message
     */
    private static void exitApplication() {
        System.out.println("Thank you for using " + APP_NAME + ". Goodbye!");
    }
}