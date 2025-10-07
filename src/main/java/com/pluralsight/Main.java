package com.pluralsight;

import java.util.Scanner;

public class Main {

    // maximum number of vehicles the array can hold
    private static final int MAX_VEHICLES = 20;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // array to hold up to 20 vehicles
        Vehicle[] vehicles = new Vehicle[MAX_VEHICLES];

        // how many vehicles are actually in the array right now
        int vehicleCount = 0;

        // preload the first 6 vehicles
        vehicles[vehicleCount++] = new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500.0f);
        vehicles[vehicleCount++] = new Vehicle(101122, "Toyota Camry", "Blue", 60000, 11000.0f);
        vehicles[vehicleCount++] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700.0f);
        vehicles[vehicleCount++] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500.0f);
        vehicles[vehicleCount++] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500.0f);
        vehicles[vehicleCount++] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000.0f);

        // main loop
        while (true) {
            printMenu();
            System.out.print("Enter your command: ");

            // read the command (handle non-number safely)
            int command;
            if (scanner.hasNextInt()) {
                command = scanner.nextInt();
                scanner.nextLine(); // eat the leftover newline so nextLine works later
            } else {
                // not a number, show message and try again
                String bad = scanner.nextLine(); // consume it
                System.out.println("Please enter a number from the menu.");
                System.out.println();
                continue;
            }

            switch (command) {
                case 1:
                    listAllVehicles(vehicles, vehicleCount);
                    break;
                case 2:
                    findByMakeModel(scanner, vehicles, vehicleCount);
                    break;
                case 3:
                    findByPriceRange(scanner, vehicles, vehicleCount);
                    break;
                case 4:
                    findByColor(scanner, vehicles, vehicleCount);
                    break;
                case 5:
                    vehicleCount = addVehicle(scanner, vehicles, vehicleCount);
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Unknown command. Please choose 1-6.");
                    break;
            }

            System.out.println(); // blank line between actions
        }
    }

    // prints the menu text
    private static void printMenu() {
        System.out.println("What do you want to do?");
        System.out.println(" 1 - List all vehicles");
        System.out.println(" 2 - Search by make/model");
        System.out.println(" 3 - Search by price range");
        System.out.println(" 4 - Search by color");
        System.out.println(" 5 - Add a vehicle");
        System.out.println(" 6 - Quit");
    }

    // option 1: list all vehicles
    private static void listAllVehicles(Vehicle[] vehicles, int count) {
        if (count == 0) {
            System.out.println("No vehicles in inventory.");
            return;
        }
        System.out.println("VehicleId | Make/Model | Color | Odometer | Price");
        System.out.println("---------------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.println(vehicles[i].toLine());
        }
    }

    // option 2: find by make/model (substring, case-insensitive)
    private static void findByMakeModel(Scanner scanner, Vehicle[] vehicles, int count) {
        System.out.print("Enter make/model to search: ");
        String term = scanner.nextLine().trim().toLowerCase();

        int found = 0;
        for (int i = 0; i < count; i++) {
            String mm = vehicles[i].getMakeModel();
            if (mm != null && mm.toLowerCase().indexOf(term) >= 0) {
                if (found == 0) {
                    System.out.println("Matches:");
                }
                System.out.println(vehicles[i].toLine());
                found++;
            }
        }

        if (found == 0) {
            System.out.println("No vehicles match that make/model.");
        }
    }

    // option 3: find by price range (inclusive)
    private static void findByPriceRange(Scanner scanner, Vehicle[] vehicles, int count) {
        System.out.print("Enter minimum price: ");
        if (!scanner.hasNextFloat()) {
            System.out.println("Please enter a number for price.");
            scanner.nextLine(); // clear
            return;
        }
        float min = scanner.nextFloat();

        System.out.print("Enter maximum price: ");
        if (!scanner.hasNextFloat()) {
            System.out.println("Please enter a number for price.");
            scanner.nextLine(); // clear
            return;
        }
        float max = scanner.nextFloat();
        scanner.nextLine(); // eat newline

        if (max < min) {
            System.out.println("Maximum must be greater than or equal to minimum.");
            return;
        }

        int found = 0;
        for (int i = 0; i < count; i++) {
            float p = vehicles[i].getPrice();
            if (p >= min && p <= max) {
                if (found == 0) {
                    System.out.println("Matches:");
                }
                System.out.println(vehicles[i].toLine());
                found++;
            }
        }

        if (found == 0) {
            System.out.println("No vehicles found in that price range.");
        }
    }

    // option 4: find by color (exact word match, case-insensitive)
    private static void findByColor(Scanner scanner, Vehicle[] vehicles, int count) {
        System.out.print("Enter color to search: ");
        String wanted = scanner.nextLine().trim().toLowerCase();

        int found = 0;
        for (int i = 0; i < count; i++) {
            String c = vehicles[i].getColor();
            if (c != null && c.toLowerCase().equals(wanted)) {
                if (found == 0) {
                    System.out.println("Matches:");
                }
                System.out.println(vehicles[i].toLine());
                found++;
            }
        }

        if (found == 0) {
            System.out.println("No vehicles match that color.");
        }
    }

    // option 5: add a vehicle (appends to the array if there is room)
    private static int addVehicle(Scanner scanner, Vehicle[] vehicles, int count) {
        if (count >= MAX_VEHICLES) {
            System.out.println("Inventory is full. Cannot add more vehicles.");
            return count;
        }

        System.out.println("Enter vehicle details.");

        System.out.print("Vehicle ID (long): ");
        if (!scanner.hasNextLong()) {
            System.out.println("Please enter a whole number for Vehicle ID.");
            scanner.nextLine(); // clear
            return count;
        }
        long id = scanner.nextLong();
        scanner.nextLine(); // eat newline

        System.out.print("Make/Model: ");
        String mm = scanner.nextLine();

        System.out.print("Color: ");
        String color = scanner.nextLine();

        System.out.print("Odometer Reading (int): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Please enter a whole number for odometer.");
            scanner.nextLine(); // clear
            return count;
        }
        int odo = scanner.nextInt();

        System.out.print("Price (float): ");
        if (!scanner.hasNextFloat()) {
            System.out.println("Please enter a number for price.");
            scanner.nextLine(); // clear
            return count;
        }
        float price = scanner.nextFloat();
        scanner.nextLine(); // eat newline

        vehicles[count] = new Vehicle(id, mm, color, odo, price);
        System.out.println("Vehicle added.");
        return count + 1;
    }
}
