import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Utility class that provides various operations for managing a collection
 * of {@link MusicalInstrument} objects. Includes menu handling, filtering,
 * sorting, duplicate detection, warranty checking, and generating financial reports.
 */
public class InstrumentManager {

    /**
     * Prints the main menu with all available program options.
     */
    public static void printMenu() {
        System.out.println("========= MENU =========");
        System.out.println("A - Save instruments in JSON file");
        System.out.println("B - Load instruments from JSON file");
        System.out.println("C - Display implementation type of the Set");
        System.out.println("D - Verify duplicate instruments");
        System.out.println("E - Remove instruments by price");
        System.out.println("F - Find guitar with the most strings");
        System.out.println("G - Order drums by number of drums");
        System.out.println("H - Show instruments that have warranty");
        System.out.println("I - Generate financial report by type");
        System.out.println("J - Exit program");
        System.out.println("========================");
    }

    /**
     * Creates and returns a predefined set of musical instruments.
     *
     * @return a {@code HashSet} containing guitars and drum sets
     */
    public static Set<MusicalInstrument> addToTheSet() {
        Set<MusicalInstrument> instruments = new HashSet<>(
                Set.of(
                        new Guitar("Fender", 4500.00, LocalDate.of(2025, 12, 31), GuitarType.ELECTRIC, 6),
                        new Guitar("Yamaha", 1200.00, LocalDate.of(2026, 3, 15), GuitarType.ACOUSTIC, 4),
                        new Guitar("Alhambra", 2850.00, LocalDate.of(2024, 11, 25), GuitarType.CLASSIC, 5),
                        new DrumSet("Roland", 6500.00, LocalDate.of(2027, 1, 1), DrumType.ELECTRONIC, 5, 3),
                        new DrumSet("Tama", 3200.00, LocalDate.of(2025, 6, 30), DrumType.ACOUSTIC, 4, 2),
                        new DrumSet("Pearl", 800.00, LocalDate.of(2026, 10, 10), DrumType.ACOUSTIC, 3, 1)
                )
        );
        System.out.println("The following instruments were added: ");
        return instruments;
    }

    /**
     * Returns the concrete class name of the Set implementation.
     *
     * @param instruments a set of instruments
     * @return the class name or a message if the set is null/empty
     */
    public static String displaySetImplementation(Set<MusicalInstrument> instruments) {
        if (instruments == null || instruments.isEmpty()) {
            System.out.println("The instrument set is empty or null.");
            return "There are no instruments";
        }
        return instruments.getClass().getName();
    }

    /**
     * Attempts to add a duplicate instrument to the provided set.
     * If the duplicate already exists, it will not be added.
     *
     * @param instruments the set to check for duplicates
     */
    public static void verifyDuplicates(Set<MusicalInstrument> instruments) {
        if (instruments == null || instruments.isEmpty()) {
            System.out.println("There are no instruments.");
            return;
        }

        Guitar guitar = new Guitar("Yamaha", 1200.00, LocalDate.of(2026, 3, 15),
                GuitarType.ACOUSTIC, 4);

        boolean added = instruments.add(guitar);

        if (!added)
            System.out.println("A duplicate has been detected, but not added.");
        else
            System.out.println("A duplicate has been added.");
    }

    /**
     * Removes all instruments whose price exceeds a user-provided threshold.
     *
     * @param instruments the set of instruments to filter
     * @param scanner     scanner used to read user input
     */
    public static void removeByPrice(Set<MusicalInstrument> instruments, Scanner scanner) {
        if (instruments == null || instruments.isEmpty()) {
            System.out.println("There are no instruments.");
            return;
        }
        System.out.println("Enter a price: ");
        double price = scanner.nextFloat();
        System.out.println("Instruments with price over " + price + " dollars are eliminated.");
        instruments.removeIf(i -> i.getPrice() > price);
    }

    /**
     * Finds the guitar with the highest number of strings.
     *
     * @param instruments the set of instruments to search
     * @return the guitar with the most strings, or null if no guitars exist
     */
    public static Guitar guitarWithTheMostStrings(Set<MusicalInstrument> instruments) {
        if (instruments == null || instruments.isEmpty()) {
            System.out.println("There are no instruments.");
            return null;
        }

        return instruments.stream()
                .filter(Guitar.class::isInstance)
                .map(Guitar.class::cast)
                .max(Comparator.comparing(Guitar::getNumberOfStrings))
                .orElse(null);
    }

    /**
     * Returns a set of drum sets ordered by increasing number of drums.
     *
     * @param instruments the set to sort
     * @return a sorted set of drum sets
     */
    public static Set<DrumSet> orderByNumberOfDrums(Set<MusicalInstrument> instruments) {
        if (instruments == null || instruments.isEmpty()) {
            System.out.println("There are no instruments.");
            return null;
        }

        return instruments.stream()
                .filter(DrumSet.class::isInstance)
                .map(DrumSet.class::cast)
                .sorted(Comparator.comparing(DrumSet::getNumberOfDrums))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    /**
     * Returns all instruments whose warranty has not expired.
     *
     * @param instruments the set to filter
     * @return a set containing only instruments still under warranty
     */
    public static Set<MusicalInstrument> getInstrumentsWithWarranty(Set<MusicalInstrument> instruments) {
        if (instruments == null || instruments.isEmpty()) {
            System.out.println("There are no instruments.");
            return null;
        }

        return instruments.stream()
                .filter(i -> LocalDate.now().isBefore(i.getWarrantyExpirationDate()))
                .collect(Collectors.toSet());
    }

    /**
     * Prints a financial summary grouped by instrument type, including:
     * <ul>
     *     <li>number of items</li>
     *     <li>total value</li>
     *     <li>average price</li>
     *     <li>maximum price</li>
     * </ul>
     *
     * @param instruments the set to summarize
     */
    public static void printFinancialReportByType(Set<MusicalInstrument> instruments) {
        if (instruments == null || instruments.isEmpty()) {
            System.out.println("There are no instruments.");
            return;
        }

        Map<String, DoubleSummaryStatistics> statisticsMap =
                instruments.stream().collect(Collectors.groupingBy(
                        i -> i.getClass().getSimpleName(),
                        Collectors.summarizingDouble(MusicalInstrument::getPrice)
                ));

        System.out.println("**** FINANCIAL STOCK REPORT ****");
        statisticsMap.forEach((type, stats) -> {
            System.out.printf(
                    "Instrument: %-15s | Stock: %-3d | Total: %-10.2f | Average: %-10.2f | Max: %.2f%n",
                    type, stats.getCount(), stats.getSum(), stats.getAverage(), stats.getMax()
            );
        });
    }
}
