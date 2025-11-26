package App;
import java.io.*;

/**
 * The {@code BinaryFileManager} class provides utility methods for object persistence
 * using Java Serialization.
 * <p>
 * This class handles the low-level details of writing objects to binary files (serialization)
 * and reading them back into memory (deserialization). It is used to save the state of
 * the equipment inventory between application runs.
 * </p>
 */
public class BinaryFileManager {

    /**
     * Serializes a given object and saves it to a specified file.
     * <p>
     * This method opens a {@link FileOutputStream} and uses an {@link ObjectOutputStream}
     * to write the object state to the disk. If an I/O error occurs, the stack trace
     * is printed to the standard error stream.
     * </p>
     *
     * @param o   The object to be serialized. This object (and its internal fields)
     * must implement the {@link Serializable} interface.
     * @param fis The file path or name (as a String) where the object will be saved.
     */
    static void serializeData(Object o, String fis) {
        try {
            FileOutputStream f = new FileOutputStream(fis);
            ObjectOutputStream oos = new ObjectOutputStream(f);
            oos.writeObject(o);
            oos.close();
            f.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Deserializes an object from a specified binary file.
     * <p>
     * This method reads a file using {@link FileInputStream} and reconstructs the object
     * using {@link ObjectInputStream}.
     * </p>
     *
     * @param fis The file path or name (as a String) from which to read the object.
     * @return The deserialized {@link Object}, or {@code null} if an {@link IOException}
     * or {@link ClassNotFoundException} occurs during the process.
     * The caller is responsible for casting this object to the expected type.
     */
    static Object deserializeData(String fis) {
        try {
            FileInputStream f = new FileInputStream(fis);
            ObjectInputStream ois = new ObjectInputStream(f);
            Object o = ois.readObject();
            ois.close();
            f.close();
            return o;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}