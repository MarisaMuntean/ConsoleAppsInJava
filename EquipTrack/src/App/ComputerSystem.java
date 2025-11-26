package App;

import java.io.Serializable;

/**
 * The {@code ComputerSystem} class represents a specific type of {@link ElectronicEquipment}
 * used for computing tasks.
 * <p>
 * This class extends the base equipment functionality by adding specifications unique to
 * computers, such as monitor type, processor speed, hard drive capacity, and the currently
 * installed operating system.
 * </p>
 *
 */
public class ComputerSystem extends ElectronicEquipment {

    /**
     * The type or model of the monitor associated with the system.
     */
    private String monitorType;

    /**
     * The speed of the processor (CPU) in GHz.
     */
    private float processorSpeed;

    /**
     * The storage capacity of the Hard Disk Drive (HDD) in GB.
     */
    private int hddCapacity;

    /**
     * The current operating system installed on the computer.
     */
    private OperatingSystem operatingSystem;

    /**
     * Constructs a new {@code ComputerSystem} with the specified inventory and hardware details.
     *
     * @param name            The brand or model name of the computer.
     * @param inventoryNumber The unique inventory identifier.
     * @param price           The monetary value of the system.
     * @param warehouseZone   The storage zone in the warehouse.
     * @param status          The current status (Purchased, Exposed, Sold).
     * @param monitorType     The type description of the monitor.
     * @param processorSpeed  The speed of the processor (e.g., 3.5 GHz).
     * @param hddCapacity     The hard drive capacity (e.g., 500 GB).
     * @param operatingSystem The initially installed operating system.
     */
    public ComputerSystem(String name, int inventoryNumber, float price, char warehouseZone, Status status, String monitorType, float processorSpeed, int hddCapacity, OperatingSystem operatingSystem) {
        super(name, inventoryNumber, price, warehouseZone, status);
        this.monitorType = monitorType;
        this.processorSpeed = processorSpeed;
        this.hddCapacity = hddCapacity;
        this.operatingSystem = operatingSystem;
    }

    /**
     * Returns a string representation of the Computer System.
     * <p>
     * Includes hardware specifications (Monitor, CPU, HDD, OS) combined with the
     * base {@link ElectronicEquipment} details.
     * </p>
     *
     * @return A formatted string describing the computer system.
     */
    @Override
    public String toString() {
        return "Computer system{" +
                "monitorType='" + monitorType + '\'' +
                ", processorSpeed=" + processorSpeed +
                ", hddCapacity=" + hddCapacity +
                ", operatingSystem=" + operatingSystem +
                "} " + super.toString();
    }

    /**
     * Installs or updates the operating system on this computer.
     *
     * @param operatingSystem The new {@link OperatingSystem} to set (WINDOWS or LINUX).
     */
    public void setOperatingSystem(OperatingSystem operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    /**
     * Retrieves the currently installed operating system.
     *
     * @return The {@link OperatingSystem} enum value.
     */
    public OperatingSystem getOperatingSystem() {
        return operatingSystem;
    }

    /**
     * Updates the monitor type description.
     *
     * @param monitorType The new monitor type string.
     */
    public void setMonitorType(String monitorType) {
        this.monitorType = monitorType;
    }

    /**
     * Updates the processor speed.
     *
     * @param processorSpeed The new speed value.
     */
    public void setProcessorSpeed(float processorSpeed) {
        this.processorSpeed = processorSpeed;
    }

    /**
     * Updates the hard drive capacity.
     *
     * @param hddCapacity The new capacity value.
     */
    public void setHddCapacity(int hddCapacity) {
        this.hddCapacity = hddCapacity;
    }

    /**
     * Retrieves the monitor type.
     *
     * @return The monitor description.
     */
    public String getMonitorType() {
        return monitorType;
    }

    /**
     * Retrieves the processor speed.
     *
     * @return The speed of the processor.
     */
    public float getProcessorSpeed() {
        return processorSpeed;
    }

    /**
     * Retrieves the HDD capacity.
     *
     * @return The hard drive capacity.
     */
    public int getHddCapacity() {
        return hddCapacity;
    }
}

/**
 * Enumeration representing the supported Operating Systems for computer systems.
 * <ul>
 * <li>{@link #WINDOWS} - Microsoft Windows Operating System.</li>
 * <li>{@link #LINUX} - Linux-based Operating System.</li>
 * </ul>
 */
enum OperatingSystem implements Serializable {
    WINDOWS,

    LINUX
}