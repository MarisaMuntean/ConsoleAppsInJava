import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Abstract base class representing a generic musical instrument.
 * Stores common properties such as manufacturer, price, and warranty expiration date.
 *
 * <p>The class uses Jackson's {@code @JsonTypeInfo} annotation to ensure
 * that type metadata is stored during JSON serialization, allowing correct
 * deserialization of subclasses.</p>
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS)
public abstract class MusicalInstrument {

    private String manufacturer;
    private double price;
    private LocalDate warrantyExpirationDate;

    /**
     * Default constructor required for JSON deserialization.
     */
    public MusicalInstrument() {
    }

    /**
     * Creates a new MusicalInstrument with the specified properties.
     *
     * @param manufacturer the manufacturer of the instrument
     * @param price the price of the instrument
     * @param warrantyExpirationDate the warranty expiration date
     */
    public MusicalInstrument(String manufacturer, double price, LocalDate warrantyExpirationDate) {
        this.manufacturer = manufacturer;
        this.price = price;
        this.warrantyExpirationDate = warrantyExpirationDate;
    }

    /** @return the warranty expiration date */
    public LocalDate getWarrantyExpirationDate() {
        return warrantyExpirationDate;
    }

    /** @param warrantyExpirationDate the new warranty expiration date */
    public void setWarrantyExpirationDate(LocalDate warrantyExpirationDate) {
        this.warrantyExpirationDate = warrantyExpirationDate;
    }

    /** @return the manufacturer name */
    public String getManufacturer() {
        return manufacturer;
    }

    /** @param manufacturer sets a new manufacturer name */
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    /** @return the price of the instrument */
    public double getPrice() {
        return price;
    }

    /** @param price sets a new price */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Compares two instruments based on manufacturer, price, and warranty date.
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MusicalInstrument that)) return false;
        return Double.compare(price, that.price) == 0 &&
                Objects.equals(manufacturer, that.manufacturer) &&
                Objects.equals(warrantyExpirationDate, that.warrantyExpirationDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(manufacturer, price, warrantyExpirationDate);
    }

    @Override
    public String toString() {
        return "MusicalInstrument{" +
                "manufacturer='" + manufacturer + '\'' +
                ", price=" + price +
                ", warrantyExpirationDate=" + warrantyExpirationDate +
                '}';
    }
}
