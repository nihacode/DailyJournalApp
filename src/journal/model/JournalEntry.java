package journal.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Model class for a journal entry (OOP: Encapsulation). Added title for custom naming.
 */
public class JournalEntry implements Serializable {
    private Date date;
    private String content; // Plain text
    private String title;   // Custom title

    public JournalEntry(Date date, String content, String title) {
        this.date = date;
        this.content = content;
        this.title = title != null && !title.trim().isEmpty() ? title.trim() : "Untitled";  // FIXED: Default to "Untitled" only (no date)
    }

    public Date getDate() {
        return date;
    }

    public String getContent() {
        return content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title != null && !title.trim().isEmpty() ? title.trim() : "Untitled";  // FIXED: Default to "Untitled" only
    }

    @Override
    public String toString() {
        return title + " - " + date.toString();  // Date added here, but renderer uses similar
    }
}