package App;

import java.io.Serializable;

/**
 * The {@code Copier} class represents a specific type of {@link ElectronicEquipment}
 * used for duplicating documents.
 * <p>
 * This class extends the general equipment functionality by tracking specifications
 * unique to photocopiers, specifically the toner yield (pages per toner) and the
 * supported copying format (e.g., A3, A4).
 * </p>
 *
 * @author Student Name
 * @version 1.0
 */
public class Copier extends ElectronicEquipment {

    /**
     * The estimated number of pages that can be copied with a single toner cartridge.
     */
    private int pagesPerToner;

    /**
     * The maximum or standard paper format supported by the copier.
     */
    private Format format;

    /**
     * Constructs a new {@code Copier} with the specified inventory and technical details.
     *
     * @param name            The brand or model name of the copier.
     * @param inventoryNumber The unique inventory identifier.
     * @param price           The monetary value of the copier.
     * @param warehouseZone   The storage zone in the warehouse.
     * @param status          The current status (Purchased, Exposed, Sold).
     * @param p_ton           The number of pages capable of being printed per toner cartridge.
     * @param format          The supported paper format (from {@link Format}).
     */
    public Copier(String name, int inventoryNumber, float price, char warehouseZone, Status status, int p_ton, Format format) {
        super(name, inventoryNumber, price, warehouseZone, status);
        this.pagesPerToner = p_ton;
        this.format = format;
    }

    /**
     * Updates the toner capacity specification.
     *
     * @param p_ton The new number of pages per toner to set.
     */
    public void setP_ton(int p_ton) {
        this.pagesPerToner = p_ton;
    }

    /**
     * Updates the supported paper format.
     *
     * @param format The new {@link Format} to set (e.g., A3, A4).
     */
    public void setFormat(Format format) {
        this.format = format;
    }

    /**
     * Retrieves the toner capacity.
     *
     * @return The number of pages per toner.
     */
    public int getP_ton() {
        return pagesPerToner;
    }

    /**
     * Retrieves the supported paper format.
     *
     * @return The {@link Format} enum value.
     */
    public Format getFormat() {
        return format;
    }

    /**
     * Returns a string representation of the Copier.
     * <p>
     * Includes the toner capacity and format combined with the base {@link ElectronicEquipment} details.
     * </p>
     *
     * @return A formatted string describing the copier.
     */
    @Override
    public String toString() {
        return "Copier{" +
                "pagesPerToner=" + pagesPerToner +
                ", format=" + format +
                "} " + super.toString();
    }
}

/**
 * Enumeration representing standard ISO paper sizes supported by the copier.
 * <ul>
 * <li>{@link #A3} - Large format (297 x 420 mm).</li>
 * <li>{@link #A4} - Standard document format (210 x 297 mm).</li>
 * </ul>
 */
enum Format implements Serializable {
    A3,
    A4
}