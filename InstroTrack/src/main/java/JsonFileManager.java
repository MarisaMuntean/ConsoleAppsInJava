import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.util.Set;

/**
 * Utility class used for saving and loading sets of {@link MusicalInstrument}
 * objects to and from JSON files via Jackson.
 *
 * <p>Supports serialization of subclasses through default typing
 * and Java time API compatibility.</p>
 */
public class JsonFileManager {

    /**
     * Writes a set of instruments to a JSON file located in:
     * <pre>src/main/resources/instruments.json</pre>
     *
     * @param set the set of musical instruments to write
     */
    public static void write(Set<MusicalInstrument> set) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.activateDefaultTyping(mapper.getPolymorphicTypeValidator());

            File file = new File("src/main/resources/instruments.json");
            mapper.writeValue(file, set);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Reads and deserializes a set of instruments from the JSON file.
     *
     * @return a set of {@link MusicalInstrument} or null on failure
     */
    public static Set<MusicalInstrument> read() {
        try {
            File file = new File("src/main/resources/instruments.json");

            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());

            return mapper.readValue(file, new TypeReference<Set<MusicalInstrument>>() {});

        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
