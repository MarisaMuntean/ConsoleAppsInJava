package App;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 * The {@code Main} class serves as the entry point for the Electronic Equipment Management System.
 * <p>
 * This application manages a diverse inventory of electronic equipment including Printers,
 * Copiers, and Computer Systems. It initializes the inventory by reading from a text file,
 * and provides a console-based user interface to perform various operations such as:
 * </p>
 * <ul>
 * <li>Listing equipment by category.</li>
 * <li>Updating equipment status.</li>
 * <li>Modifying specific settings (e.g., print mode, copy format, OS).</li>
 * <li>Serializing and deserializing the database to/from binary files.</li>
 * </ul>
 *
 *
 * @author Marisa Muntean
 * @version 1.0
 */
public class Main {


    /**
     * The main method acts as the driver for the application.
     * <p>
     * It performs the following primary functions:
     * </p>
     * <ol>
     * <li>Initializes an empty list of {@link ElectronicEquipment}.</li>
     * <li>Reads raw data from the resource file {@code electronics.txt}.</li>
     * <li>Parses the text data and instantiates the specific subclasses ({@link Printer}, {@link Copier}, {@link ComputerSystem}) using a factory-like logic.</li>
     * <li>Enters an infinite loop to display the menu and process user input via the {@link InventoryManager}.</li>
     * <li>Handles file I/O exceptions if the source file is missing.</li>
     * </ol>
     *
     * @param args command-line arguments (not used in this application).
     * @throws RuntimeException if the input file {@code electronics.txt} cannot be found.
     */
    public static void main(String[] args) {
        List<ElectronicEquipment> equipmentList = new ArrayList<>();

        // Reading from "electronics.txt"
        try (Scanner fileScanner = new Scanner(new File("src/App/electronics.txt"))) {
            while (fileScanner.hasNextLine()) {
                String[] data = fileScanner.nextLine().split(";");

                // Common fields
                String name = data[0];
                int inventoryNumber = Integer.parseInt(data[1]);
                float price = Float.parseFloat(data[2]);
                char warehouseZone = data[3].charAt(0);
                Status status = Status.valueOf(data[4].toUpperCase());
                String type = data[5].replace(" ",""); // Removed spaces

                // Factory logic based on type
                if (type.equalsIgnoreCase(Printer.class.getSimpleName())) {
                    int ppm = Integer.parseInt(data[6]);
                    String resolution = data[7];
                    int pagesPerCartridge = Integer.parseInt(data[8]);
                    PrintMode printMode = PrintMode.valueOf(data[9].toUpperCase());

                    equipmentList.add(new Printer(name, inventoryNumber, price, warehouseZone, status, ppm, resolution, pagesPerCartridge, printMode));

                } else if (type.equalsIgnoreCase(Copier.class.getSimpleName())) {
                    int pagesPerToner = Integer.parseInt(data[6]);
                    Format copyFormat = Format.valueOf(data[7].toUpperCase());

                    equipmentList.add(new Copier(name, inventoryNumber, price, warehouseZone, status, pagesPerToner, copyFormat));

                } else if (type.equalsIgnoreCase(ComputerSystem.class.getSimpleName())) {
                    String monitorType = data[6];
                    float processorSpeed = Float.parseFloat(data[7]);
                    int hddCapacity = Integer.parseInt(data[8]);
                    OperatingSystem operatingSystem = OperatingSystem.valueOf(data[9].toUpperCase());

                    equipmentList.add(new ComputerSystem(name, inventoryNumber, price, warehouseZone, status, monitorType, processorSpeed, hddCapacity, operatingSystem));
                }
            }

            // Main Menu Loop
            Scanner inputScanner = new Scanner(System.in);
            while (true) {
                InventoryManager.displayMenu();
                System.out.print("Option: ");

                // Validation to prevent crashing if non-integer is entered
                if (!inputScanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    inputScanner.next(); // consume bad input
                    continue;
                }

                switch (inputScanner.nextInt()) {
                    case 1:
                        InventoryManager.displayAllEquipment(equipmentList);
                        break;
                    case 2:
                        InventoryManager.displayPrinters(equipmentList);
                        break;
                    case 3:
                        InventoryManager.displayCopiers(equipmentList);
                        break;
                    case 4:
                        InventoryManager.displayComputerSystems(equipmentList);
                        break;
                    case 5:
                        InventoryManager.updateStatus(equipmentList, inputScanner);
                        break;
                    case 6:
                        InventoryManager.setPrintMode(equipmentList, inputScanner);
                        break;
                    case 7:
                        InventoryManager.setCopyFormat(equipmentList, inputScanner);
                        break;
                    case 8:
                        InventoryManager.installOperatingSystem(equipmentList, inputScanner);
                        break;
                    case 9:
                        InventoryManager.displaySoldEquipment(equipmentList);
                        break;
                    case 10:
                        BinaryFileManager.serializeData(equipmentList, "src/App/equip.bin");
                        System.out.println("File saved successfully.");
                        break;
                    case 11:
                        // Safe casting of the deserialized object
                        @SuppressWarnings("unchecked")
                        List<ElectronicEquipment> deserializedList = (List<ElectronicEquipment>) BinaryFileManager.deserializeData("src/App/equip.bin");
                        if (deserializedList != null) {
                            for (ElectronicEquipment e : deserializedList)
                                System.out.println(e);
                        }
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException("Input file not found: " + e.getMessage());
        }
    }


}