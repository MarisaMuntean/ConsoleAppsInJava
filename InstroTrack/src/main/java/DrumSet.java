import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a drum set instrument with specific attributes such as type,
 * number of drums, and number of cymbals.
 */
public class DrumSet extends MusicalInstrument {

    private DrumType type;
    private int numberOfDrums;
    private int numberOfCymbals;

    /**
     * Creates a new drum set with the specified parameters.
     *
     * @param manufacturer the manufacturer of the drum set
     * @param price the price of the drum set
     * @param warrantyExpirationDate warranty expiration date
     * @param type type of drum set (electronic/acoustic)
     * @param numberOfDrums number of drum components
     * @param numberOfCymbals number of cymbals
     */
    public DrumSet(String manufacturer, double price, LocalDate warrantyExpirationDate,
                   DrumType type, int numberOfDrums, int numberOfCymbals) {
        super(manufacturer, price, warrantyExpirationDate);
        this.type = type;
        this.numberOfDrums = numberOfDrums;
        this.numberOfCymbals = numberOfCymbals;
    }

    /** Default constructor for JSON deserialization. */
    public DrumSet() {
    }

    /** @return type of drum set */
    public DrumType getType() {
        return type;
    }

    /** @param type sets a new drum set type */
    public void setType(DrumType type) {
        this.type = type;
    }

    /** @return number of drums */
    public int getNumberOfDrums() {
        return numberOfDrums;
    }

    /** @param numberOfDrums sets a new number of drums */
    public void setNumberOfDrums(int numberOfDrums) {
        this.numberOfDrums = numberOfDrums;
    }

    /** @return number of cymbals */
    public int getNumberOfCymbals() {
        return numberOfCymbals;
    }

    /** @param numberOfCymbals sets a new number of cymbals */
    public void setNumberOfCymbals(int numberOfCymbals) {
        this.numberOfCymbals = numberOfCymbals;
    }

    /**
     * Compares drum sets including base attributes and drum-specific attributes.
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof DrumSet drumSet)) return false;
        if (!super.equals(o)) return false;
        return numberOfDrums == drumSet.numberOfDrums &&
                numberOfCymbals == drumSet.numberOfCymbals &&
                type == drumSet.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), type, numberOfDrums, numberOfCymbals);
    }

    @Override
    public String toString() {
        return "DrumSet{" +
                "type=" + type +
                ", numberOfDrums=" + numberOfDrums +
                ", numberOfCymbals=" + numberOfCymbals +
                "} " + super.toString();
    }
}
/**
 * Enumeration of drum set types.
 */
enum DrumType
{
    ELECTRONIC,
    ACOUSTIC
}
