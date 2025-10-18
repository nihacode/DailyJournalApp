package journal.util;

import journal.model.JournalEntry;

import java.io.*;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

/**
 * Utility for file I/O of journal entries. Handles serialization.
 * Uses exception handling for IO errors.
 */
public class FileHandler {
    private static final String ENTRIES_FILE = "journal.dat";

    public void saveEntries(Enumeration<JournalEntry> entries) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ENTRIES_FILE))) {
            List<JournalEntry> entryList = new ArrayList<>();
            while (entries.hasMoreElements()) {
                entryList.add(entries.nextElement());
            }
            oos.writeObject(entryList);
        } catch (IOException ex) {
            throw new RuntimeException("Failed to save entries: " + ex.getMessage(), ex);
        }
    }

    @SuppressWarnings("unchecked")
    public List<JournalEntry> loadEntries() {
        File file = new File(ENTRIES_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<JournalEntry>) ois.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            throw new RuntimeException("Failed to load entries: " + ex.getMessage(), ex);
        }
    }
}