package ch.bfh;

import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);

    public void printMenu() {
        System.out.println("Welcome to the Garage Management System");
        System.out.println("1. Create a new Garage");
        System.out.println("2. Add a Vehicle");
        System.out.println("3. Remove a Vehicle");
        System.out.println("4. List all Vehicles");
        System.out.println("5. Exit");
        System.out.print("Please select an option: ");

        int choice = scanner.nextInt();
        handleMenuChoice(choice);
    }

    private void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                System.out.println("Creating a new Garage...");
                // Code to create a new Garage
                break;
            case 2:
                System.out.println("Adding a new Vehicle...");
                // Code to add a Vehicle
                break;
            case 3:
                System.out.println("Removing a Vehicle...");
                // Code to remove a Vehicle
                break;
            case 4:
                System.out.println("Listing all Vehicles...");
                // Code to list all Vehicles
                break;
            case 5:
                System.out.println("Exiting the system. Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                printMenu();
                break;
        }
    }


    public void selectOption() {
    }
}
