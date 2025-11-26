package App;

import java.util.List;
import java.util.Scanner;

/**
 * The {@code InventoryManager} class provides a collection of static utility methods
 * to manage the lifecycle and display of electronic equipment.
 * <p>
 * This class acts as the "Service Layer" or "Business Logic Layer" of the application.
 * It separates the logic of filtering, updating, and displaying data from the main
 * execution loop. It relies on Java Streams for efficient data processing and
 * handling user input via a shared {@link Scanner}.
 * </p>
 *
 * @author Student Name
 * @version 1.0
 */
public class InventoryManager {

    /**
     * Displays the main interactive menu options to the standard output.
     * <p>
     * Lists all available operations the user can perform, including viewing specific
     * categories of equipment, updating their status, and saving/loading data.
     * </p>
     */
    public static void displayMenu() {
        System.out.println("\n--- ELECTRONIC EQUIPMENT MANAGEMENT ---");
        System.out.println("1.  Display all equipment");
        System.out.println("2.  Display printers only");
        System.out.println("3.  Display copiers only");
        System.out.println("4.  Display computer systems only");
        System.out.println("5.  Update equipment status");
        System.out.println("6.  Set print mode (Printers only)");
        System.out.println("7.  Set copy format (Copiers only)");
        System.out.println("8.  Install OS (Computer Systems only)");
        System.out.println("9.  Display sold equipment");
        System.out.println("10. Save data (Serialize to equip.bin)");
        System.out.println("11. Load data (Deserialize from equip.bin)");
        System.out.println("0.  Exit");
    }

    /**
     * Iterates through the entire inventory and prints the details of every item.
     *
     * @param equipmentList The complete list of {@link ElectronicEquipment} to display.
     */
    public static void displayAllEquipment(List<ElectronicEquipment> equipmentList) {
        for (ElectronicEquipment item : equipmentList)
            System.out.println(item);
    }

    /**
     * Filters and displays only the items that are instances of {@link Printer}.
     *
     * @param equipmentList The source list of equipment.
     */
    public static void displayPrinters(List<ElectronicEquipment> equipmentList) {
        equipmentList
                .stream()
                .filter(i -> i instanceof Printer)
                .forEach(System.out::println);
    }

    /**
     * Filters and displays only the items that are instances of {@link Copier}.
     * <p>
     * This method uses stream mapping to cast the generic equipment to the {@code Copier} type
     * before printing, ensuring type-safe operations if further processing were needed.
     * </p>
     *
     * @param equipmentList The source list of equipment.
     */
    public static void displayCopiers(List<ElectronicEquipment> equipmentList) {
        equipmentList
                .stream()
                .filter(Copier.class::isInstance)
                .map(Copier.class::cast)
                .forEach(System.out::println);
    }

    /**
     * Filters and displays only the items that are instances of {@link ComputerSystem}.
     *
     * @param equipmentList The source list of equipment.
     */
    public static void displayComputerSystems(List<ElectronicEquipment> equipmentList) {
        equipmentList
                .stream()
                .filter(s -> s instanceof ComputerSystem) // simpler syntax
                .map(ComputerSystem.class::cast)
                .forEach(System.out::println);
    }

    /**
     * Updates the status of a specific equipment item identified by its name.
     * <p>
     * The method prompts the user for the equipment name and the new status.
     * It handles {@link IllegalArgumentException} if the user enters an invalid status string.
     * </p>
     *
     * @param equipmentList The list containing the equipment to update.
     * @param scanner       The shared {@link Scanner} instance for reading user input.
     * Note: This method does not close the scanner.
     */
    public static void updateStatus(List<ElectronicEquipment> equipmentList, Scanner scanner) {
        scanner.nextLine(); // Consume newline left-over
        System.out.print("Enter the name of the equipment to update: ");
        String inputName = scanner.nextLine();

        System.out.print("Enter new status (PURCHASED, EXPOSED, SOLD): ");
        try {
            Status newStatus = Status.valueOf(scanner.next().toUpperCase());

            equipmentList
                    .stream()
                    .filter(e -> e.getName().equalsIgnoreCase(inputName))
                    .findFirst()
                    .ifPresentOrElse(
                            e -> {
                                e.setStatus(newStatus);
                                System.out.println("Status updated.");
                            },
                            () -> System.out.println("Equipment not found.")
                    );
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status provided.");
        }
    }

    /**
     * Updates the printing mode (Color/Monochrome) for a specific {@link Printer}.
     * <p>
     * The method filters the list to ensure the target item exists and is indeed a Printer
     * before attempting to update its settings.
     * </p>
     *
     * @param equipmentList The list of equipment to search.
     * @param scanner       The shared {@link Scanner} for user input.
     */
    public static void setPrintMode(List<ElectronicEquipment> equipmentList, Scanner scanner) {
        scanner.nextLine(); // Consume newline
        System.out.print("Enter printer name: ");
        String inputName = scanner.nextLine();

        System.out.print("Enter print mode (COLOR, MONOCHROME): ");
        try {
            PrintMode newMode = PrintMode.valueOf(scanner.next().toUpperCase());

            equipmentList
                    .stream()
                    .filter(e -> e.getName().equalsIgnoreCase(inputName))
                    .filter(Printer.class::isInstance)
                    .map(Printer.class::cast)
                    .findAny()
                    .ifPresentOrElse(p -> {
                        p.setPrintMode(newMode);
                        System.out.println("Print mode updated.");
                    }, () -> System.out.println("Printer not found or update failed!"));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid print mode.");
        }
    }

    /**
     * Updates the copy format (A3/A4) for a specific {@link Copier}.
     *
     * @param equipmentList The list of equipment to search.
     * @param scanner       The shared {@link Scanner} for user input.
     */
    public static void setCopyFormat(List<ElectronicEquipment> equipmentList, Scanner scanner) {
        scanner.nextLine(); // Consume newline
        System.out.print("Enter copier name: ");
        String inputName = scanner.nextLine();

        System.out.print("Enter copy format (A3, A4): ");
        try {
            Format newFormat = Format.valueOf(scanner.next().toUpperCase());

            equipmentList
                    .stream()
                    .filter(Copier.class::isInstance)
                    .map(Copier.class::cast)
                    .filter(c -> c.getName().equalsIgnoreCase(inputName))
                    .findAny()
                    .ifPresentOrElse(c -> {
                        c.setFormat(newFormat);
                        System.out.println("Copy format updated.");
                    }, () -> System.out.println("Copier not found."));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid format.");
        }
    }

    /**
     * Installs or updates the Operating System for a specific {@link ComputerSystem}.
     *
     * @param equipmentList The list of equipment to search.
     * @param scanner       The shared {@link Scanner} for user input.
     */
    public static void installOperatingSystem(List<ElectronicEquipment> equipmentList, Scanner scanner) {
        scanner.nextLine(); // Consume newline
        System.out.print("Enter computer system name: ");
        String inputName = scanner.nextLine();

        System.out.print("Enter OS to install (WINDOWS, LINUX): ");
        try {
            OperatingSystem newOS = OperatingSystem.valueOf(scanner.next().toUpperCase());

            equipmentList
                    .stream()
                    .filter(ComputerSystem.class::isInstance)
                    .map(ComputerSystem.class::cast)
                    .filter(s -> s.getName().equalsIgnoreCase(inputName))
                    .findAny()
                    .ifPresentOrElse((s) -> {
                        s.setOperatingSystem(newOS);
                        System.out.println("Operating System installed.");
                    }, () -> System.out.println("Computer System not found."));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid OS.");
        }
    }

    /**
     * Displays all equipment currently marked with the status {@code SOLD}.
     * <p>
     * This method uses a {@code parallelStream} to filter the list concurrently,
     * which can offer performance benefits for very large data sets.
     * </p>
     *
     * @param equipmentList The list of equipment to filter.
     */
    public static void displaySoldEquipment(List<ElectronicEquipment> equipmentList) {
        System.out.println("--- Sold Equipment ---");
        equipmentList
                .parallelStream()
                .filter(e -> e.getStatus() == Status.SOLD)
                .forEachOrdered(System.out::println);
    }
}