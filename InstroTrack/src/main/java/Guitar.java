import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a guitar instrument, extending {@link MusicalInstrument}.
 * Contains additional attributes such as guitar type and number of strings.
 */
public class Guitar extends MusicalInstrument {

    private GuitarType type;
    private int numberOfStrings;

    /**
     * Creates a new guitar with the specified parameters.
     *
     * @param manufacturer the manufacturer name
     * @param price the price of the guitar
     * @param warrantyExpirationDate expiration date of the warranty
     * @param type the guitar type (electric, acoustic, etc.)
     * @param numberOfStrings how many strings the guitar has
     */
    public Guitar(String manufacturer, double price, LocalDate warrantyExpirationDate,
                  GuitarType type, int numberOfStrings) {
        super(manufacturer, price, warrantyExpirationDate);
        this.type = type;
        this.numberOfStrings = numberOfStrings;
    }

    /** Default constructor for JSON deserialization. */
    public Guitar() {
    }

    /** @return the type of the guitar */
    public GuitarType getType() {
        return type;
    }

    /** @param type sets a new guitar type */
    public void setType(GuitarType type) {
        this.type = type;
    }

    /** @return number of strings on this guitar */
    public int getNumberOfStrings() {
        return numberOfStrings;
    }

    /** @param numberOfStrings sets a new number of strings */
    public void setNumberOfStrings(int numberOfStrings) {
        this.numberOfStrings = numberOfStrings;
    }

    /**
     * Compares guitars including base instrument attributes, type, and number of strings.
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Guitar guitar)) return false;
        if (!super.equals(o)) return false;
        return numberOfStrings == guitar.numberOfStrings && type == guitar.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), type, numberOfStrings);
    }

    @Override
    public String toString() {
        return "Guitar{" +
                "type=" + type +
                ", numberOfStrings=" + numberOfStrings +
                "} " + super.toString();
    }
}
/**
 * Enumeration of supported guitar types.
 */
enum GuitarType {
    ELECTRIC,
    ACOUSTIC,
    CLASSIC
}
