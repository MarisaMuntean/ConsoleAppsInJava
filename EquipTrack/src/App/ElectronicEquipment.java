package App;

import java.io.Serializable;

/**
 * The {@code ElectronicEquipment} class serves as the abstract base class for all types of
 * electronics in the inventory system (e.g., Printers, Copiers, Computer Systems).
 * <p>
 * It encapsulates common attributes shared by all equipment, such as name, inventory number,
 * price, location, and current status. This class implements {@link Serializable} to allow
 * object persistence to binary files.
 * </p>
 *
 */

public abstract class ElectronicEquipment implements Serializable {
    /**
     * The brand name or model of the equipment.
     */
    private String name;
    /**
     * A unique identifier assigned to the equipment for inventory tracking.
     */
    private int inventoryNumber;
    /**
     * The current monetary value of the equipment.
     */
    private float price;
    /**
     * A character code representing the specific zone in the warehouse where the item is stored.
     */
    private char warehouseZone;
    /**
     * The current lifecycle status of the equipment (e.g., PURCHASED, SOLD).
     */
    private Status status;

    /**
     * Constructs a new {@code ElectronicEquipment} object with the specified details.
     *
     * @param name            The model of the equipment.
     * @param inventoryNumber The unique inventory identification number.
     * @param price           The price of the equipment.
     * @param warehouseZone   The character code for the warehouse zone.
     * @param status          The initial status of the equipment (from {@link Status}).
     */
    public ElectronicEquipment(String name, int inventoryNumber, float price, char warehouseZone, Status status) {
        this.name = name;
        this.inventoryNumber = inventoryNumber;
        this.price = price;
        this.warehouseZone = warehouseZone;
        this.status = status;
    }

    /**
     * Retrieves the name/model of the equipment.
     *
     * @return A {@code String} representing the name.
     */

    public String getName() {
        return name;
    }

    /**
     * Retrieves the unique inventory number.
     *
     * @return An {@code int} representing the inventory number.
     */
    public int getInventoryNumber() {
        return inventoryNumber;
    }
    /**
     * Retrieves the price of the equipment.
     *
     * @return A {@code float} representing the price.
     */
    public float getPrice() {
        return price;
    }
    /**
     * Retrieves the warehouse zone code.
     *
     * @return A {@code char} representing the storage zone.
     */
    public char getWarehouseZone() {
        return warehouseZone;
    }
    /**
     * Retrieves the current status of the equipment.
     *
     * @return The {@link Status} enum value.
     */
    public Status getStatus() {
        return status;
    }
    /**
     * Updates the name/model of the equipment.
     *
     * @param name The new name to set.
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Updates the name/model of the equipment.
     *
     * @param inventoryNumber The new name to set.
     */
    public void setInventoryNumber(int inventoryNumber) {
        this.inventoryNumber = inventoryNumber;
    }
    /**
     * Updates the price of the equipment.
     *
     * @param price The new price to set.
     */
    public void setPrice(float price) {
        this.price = price;
    }
    /**
     * Updates the warehouse zone.
     *
     * @param warehouseZone The new zone character to set.
     */
    public void setWarehouseZone(char warehouseZone) {
        this.warehouseZone = warehouseZone;
    }
    /**
     * Updates the lifecycle status of the equipment.
     *
     * @param status The new {@link Status} to set.
     */
    public void setStatus(Status status) {
        this.status = status;
    }
    /**
     * Returns a string representation of the electronic equipment.
     * <p>
     * The format includes the class type, name, inventory number, price, zone, and status.
     * </p>
     *
     * @return A formatted string describing the object.
     */
    @Override
    public String toString() {
        return "Echipament{" +
                "name='" + name + '\'' +
                ", inventoryNumber=" + inventoryNumber +
                ", price=" + price +
                ", warehouseZone=" + warehouseZone +
                ", status=" + status +
                '}';
    }
}
/**
 * Enumeration representing the possible lifecycle states of an electronic equipment item.
 * <ul>
 * <li>{@link #PURCHASED} - The item has been bought by the company but not yet displayed or sold.</li>
 * <li>{@link #EXPOSED} - The item is currently on display in the showroom.</li>
 * <li>{@link #SOLD} - The item has been sold to a customer.</li>
 * </ul>
 */
enum Status implements Serializable{
    PURCHASED,
    EXPOSED,
    SOLD
}

