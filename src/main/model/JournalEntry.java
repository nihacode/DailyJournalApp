package main.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JournalEntry implements Serializable {
    private String title;
    private String content;
    private LocalDateTime dateTime;

    public JournalEntry(String title, String content) {
        this.title = title;
        this.content = content;
        this.dateTime = LocalDateTime.now();
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return dateTime.format(formatter);
    }

    @Override
    public String toString() {
        return "Title: " + title + "\nDate: " + getDateTime() + "\n\n" + content + "\n";
    }
}
