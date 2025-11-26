package App;

/**
 * The {@code Printer} class represents a specific type of {@link ElectronicEquipment}
 * capable of producing physical text and images on paper.
 * <p>
 * This class extends the general equipment functionality by tracking specifications
 * unique to printers, such as printing speed (PPM), resolution (DPI), cartridge yield,
 * and the printing mode (Color or Monochrome).
 * </p>
 *
 * @author Student Name
 * @version 1.0
 */
public class Printer extends ElectronicEquipment {

    /**
     * The printing speed measured in Pages Per Minute.
     */
    private int ppm;

    /**
     * The print quality resolution (e.g., "1200x600 dpi").
     */
    private String resolution;

    /**
     * The estimated number of pages that can be printed with a single cartridge.
     */
    private int pagesPerCartridge;

    /**
     * The color capability of the printer (Color or Monochrome).
     */
    private PrintMode printMode;

    /**
     * Constructs a new {@code Printer} with the specified inventory and technical details.
     *
     * @param name              The brand or model name of the printer.
     * @param inventoryNumber   The unique inventory identifier.
     * @param price             The monetary value of the printer.
     * @param warehouseZone     The storage zone in the warehouse.
     * @param status            The current status (Purchased, Exposed, Sold).
     * @param ppm               The speed in Pages Per Minute.
     * @param resolution        The resolution string (e.g., "1200 dpi").
     * @param pagesPerCartridge The average yield per cartridge.
     * @param printMode         The printing mode (from {@link PrintMode}).
     */
    public Printer(String name, int inventoryNumber, float price, char warehouseZone, Status status, int ppm, String resolution, int pagesPerCartridge, PrintMode printMode) {
        super(name, inventoryNumber, price, warehouseZone, status);
        this.ppm = ppm;
        this.resolution = resolution;
        this.pagesPerCartridge = pagesPerCartridge;
        this.printMode = printMode;
    }

    /**
     * Updates the printing speed.
     *
     * @param ppm The new Pages Per Minute value.
     */
    public void setPpm(int ppm) {
        this.ppm = ppm;
    }

    /**
     * Updates the resolution string.
     *
     * @param resolution The new resolution description.
     */
    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    /**
     * Updates the cartridge yield.
     *
     * @param pagesPerCartridge The new number of pages per cartridge.
     */
    public void setPagesPerCartridge(int pagesPerCartridge) {
        this.pagesPerCartridge = pagesPerCartridge;
    }

    /**
     * Updates the printing mode.
     *
     * @param printMode The new {@link PrintMode} (Color or Monochrome).
     */
    public void setPrintMode(PrintMode printMode) {
        this.printMode = printMode;
    }

    /**
     * Retrieves the printing speed.
     *
     * @return The speed in Pages Per Minute.
     */
    public int getPpm() {
        return ppm;
    }

    /**
     * Retrieves the resolution.
     *
     * @return A string describing the print quality.
     */
    public String getResolution() {
        return resolution;
    }

    /**
     * Retrieves the cartridge yield.
     *
     * @return The number of pages per cartridge.
     */
    public int getPagesPerCartridge() {
        return pagesPerCartridge;
    }

    /**
     * Retrieves the current print mode.
     *
     * @return The {@link PrintMode} enum value.
     */
    public PrintMode getPrintMode() {
        return printMode;
    }

    /**
     * Returns a string representation of the Printer.
     * <p>
     * Includes the speed, resolution, yield, and mode combined with the
     * base {@link ElectronicEquipment} details.
     * </p>
     *
     * @return A formatted string describing the printer.
     */
    @Override
    public String toString() {
        return "Printer{" +
                "ppm=" + ppm +
                ", resolution='" + resolution + '\'' +
                ", pagesPerCartridge=" + pagesPerCartridge +
                ", printMode=" + printMode +
                "} " + super.toString();
    }
}

/**
 * Enumeration representing the color capabilities of a printer.
 * <ul>
 * <li>{@link #COLOR} - The printer supports full-color printing.</li>
 * <li>{@link #MONOCHROME} - The printer only supports Black & White (Grayscale) printing.</li>
 * </ul>
 */
enum PrintMode {

    COLOR,
    MONOCHROME
}