# EquipTrack

## Project Description

**EquipTrack** is a Java console application designed to manage electronic equipment and inventory. It enables the organization, tracking, and updating of devices such as computers, printers, and copiers, while ensuring data persistence through binary files (serialization).

The project uses a class hierarchy and enumerations to define equipment types and their specific attributes, providing a clear and maintainable structure.

---

## Key Features

* Add, update, and delete electronic equipment.
* List all equipment or filter by type (Printer, Copier, ComputerSystem).
* Set print mode for printers (COLOR, MONOCHROME).
* Set copy format for copiers (A3, A4).
* Install or update the operating system on computer systems (WINDOWS, LINUX).
* Display sold equipment (Status: SOLD).
* Persist data between sessions using binary files (`BinaryFileManager`).
* Interactive console menu for easy navigation and operation.
* Fully documented with Javadoc for easy understanding and maintenance.

---

## Project Structure

```
EquipTrack/
└── src/
    └── main/
        └── App/
            ├── BinaryFileManager.java   # binary file serialization/deserialization
            ├── ElectronicEquipment.java # base class for equipment
            ├── ComputerSystem.java      # computer class
            ├── Copier.java              # copier class
            ├── Printer.java             # printer class
            ├── InventoryManager.java    # application logic and equipment management
            ├── Status.java              # equipment status enumeration
            ├── OperatingSystem.java     # operating system enumeration
            ├── Format.java              # copier paper format enumeration
            ├── PrintMode.java           # printer print mode enumeration
            └── Main.java                # main class with interactive menu
```

---

## Classes and Responsibilities

* **ElectronicEquipment** – base class for all equipment types.
* **ComputerSystem** – represents computers with attributes: monitor type, processor speed, HDD capacity, operating system.
* **Copier** – represents copiers with attributes: pages per toner and supported paper format.
* **Printer** – represents printers with attributes: print speed, resolution, pages per cartridge, and print mode.
* **InventoryManager** – handles application logic, menu display, and equipment operations.
* **BinaryFileManager** – handles object serialization and deserialization.
* **Enumerations** – `Status`, `OperatingSystem`, `Format`, `PrintMode`.

---

## How to Run

1. Open the project in IntelliJ IDEA or any Java-compatible IDE.
2. Compile the entire project.
3. Run the main class:

```bash
java App.Main
```

4. Navigate through the interactive menu to manage equipment.

---

## Notes

* Initial data is read from the file `electronics.txt`.
* Saved data is stored in the binary file `equip.bin`.
* The application validates user input and provides informative error messages.
* The code structure allows easy extension with new equipment types or additional functionality.

# InstroTrack

## Project Description

**InstroTrack** is a Java console application for managing a collection of musical instruments. It supports guitars and drum sets, allowing detailed tracking of their attributes such as type, number of strings, number of drums and cymbals, price, and warranty expiration. The project demonstrates object-oriented design, inheritance, and JSON serialization/deserialization for persistent storage.

All classes and methods include detailed **Javadoc documentation** to describe their functionality, parameters, and expected behavior.

---

## Key Features

* Add, update, and delete musical instruments.
* Support for multiple instrument types: guitars and drum sets.
* Track detailed instrument attributes (type, number of strings/drums/cymbals, warranty date, price).
* Persist instruments to JSON and load them back using Jackson library.
* Detect duplicates and remove instruments by price.
* Sort instruments and generate financial reports.
* Filter instruments based on warranty status.
* Fully documented with Javadoc for easy understanding and maintenance.

---

## Project Structure

```
InstroTrack/
└── src/
    └── main/java/
        └── App/
            ├── Main.java                # entry point with interactive menu
            ├── InstrumentManager.java   # operations: filtering, sorting, duplicates, reports
            ├── JsonFileManager.java     # handles JSON serialization/deserialization
            ├── MusicalInstrument.java   # abstract base class for instruments
            ├── Guitar.java              # guitar class with type and number of strings
            ├── DrumSet.java             # drum set class with type, drums, and cymbals
            ├── GuitarType.java          # guitar type enumeration (ELECTRIC, ACOUSTIC, CLASSIC)
            └── DrumType.java            # drum type enumeration (ELECTRONIC, ACOUSTIC)
```

---

## Classes and Responsibilities

* **MusicalInstrument** – abstract base class storing common properties: manufacturer, price, warranty date.
* **Guitar** – extends `MusicalInstrument`, adds guitar type and number of strings.
* **DrumSet** – extends `MusicalInstrument`, adds drum set type, number of drums, and number of cymbals.
* **InstrumentManager** – provides methods for menu handling, filtering, sorting, detecting duplicates, and generating reports.
* **JsonFileManager** – handles saving and loading instruments from JSON files.
* **Enumerations** – `GuitarType` and `DrumType` for instrument classification.
* **Main** – interactive menu-driven console application that ties all functionality together.

---

## How to Run

1. Open the project in IntelliJ IDEA or any Java-compatible IDE.
2. Compile all classes.
3. Run the `Main` class to start the interactive console.
4. Use the menu to save/load instruments, inspect the collection, remove instruments, sort, or generate reports.

---

## Notes

* Instrument data is persisted in JSON format in `src/main/resources/instruments.json`.
* All classes and methods are fully documented with Javadoc.
* Designed to be extensible, allowing the addition of new instrument types or new attributes.
