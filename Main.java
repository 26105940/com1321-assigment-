/*
 * Entry point for the Bright Future Technologies Inventory Management System.
 * Creates the product manager and starts the application loop.
 */
public class Main {
    public static void main(String[] args) {
        Products manager = new Products();

        // Display initial banner once
        System.out.println("\nBRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("**************************************");

        // Keep running until the user chooses to exit
        while (!manager.userWantsToQuit()) {
            manager.processMainMenu();
        }
    }
}