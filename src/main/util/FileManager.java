package main.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import main.model.JournalEntry;

public class FileManager {
    private static final String FILE_PATH = "journals/journal.txt";

    public static void saveEntry(JournalEntry entry) throws IOException {
        File folder = new File("journals");
        if (!folder.exists()) folder.mkdir();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            bw.write(entry.toString());
            bw.write("-------------------------------------------------\n");
        }
    }

    public static List<String> loadEntries() throws IOException {
        List<String> entries = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return entries;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            StringBuilder sb = new StringBuilder();
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
            entries.add(sb.toString());
        }
        return entries;
    }
}
