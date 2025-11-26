import java.time.LocalDate;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * Entry point of the musical instrument management application.
 * Provides an interactive menu that allows the user to:
 * <ul>
 *     <li>save/load instruments from JSON</li>
 *     <li>inspect the collection</li>
 *     <li>remove instruments</li>
 *     <li>generate reports</li>
 *     <li>exit the program</li>
 * </ul>
 */
public class Main {

    public static void main(String[] args) {
/**
 * Enum representing all available menu options.
 */
        enum Cases {
            A, B, C, D, E, F, G, H, I, J

        }

        var instruments = InstrumentManager.addToTheSet();
        System.out.println(instruments);
        Set<MusicalInstrument> readInstruments = null;
        Cases c;
        while (true) {
            InstrumentManager.printMenu();
            System.out.println("Choose an option: ");
            Scanner scanner = new Scanner(System.in);
            try {
                c = Cases.valueOf(scanner.next().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid option. Please choose A, B, C, D, E, F, G, H, I, J.");
                continue;
            }

            switch (c) {
                case A -> {
                    JsonFileManager.write(instruments);
                    System.out.println("The instruments were saved in a JSON file.");
                }
                case B -> {
                    readInstruments = JsonFileManager.read();
                    if (readInstruments.isEmpty())
                        System.out.println("There are no instruments. ");
                    else {
                        System.out.printf("There are %d instruments\n", readInstruments.size());
                    }
                }
                case C -> {
                    try {
                        String implementationType = InstrumentManager.displaySetImplementation(readInstruments);
                        System.out.println("Implementation type:" + implementationType);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                case D -> InstrumentManager.verifyDuplicates(readInstruments);
                case E -> InstrumentManager.removeByPrice(readInstruments, scanner);
                case F -> System.out.println(InstrumentManager.guitarWithTheMostStrings(readInstruments));
                case G -> System.out.println(InstrumentManager.orderByNumberOfDrums(readInstruments));
                case H -> System.out.println(InstrumentManager.getInstrumentsWithWarranty(instruments));
                case I -> {
                    System.out.println("Generating financial report...");
                    InstrumentManager.printFinancialReportByType(readInstruments);
                }
                case J -> System.exit(0);
            }
        }
    }
}
