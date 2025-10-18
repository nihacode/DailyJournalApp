package journal.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Model class for a journal entry (OOP: Encapsulation).
 */
public class JournalEntry implements Serializable {
    private Date date;
    private String content; // Plain text for now (add HTML/RTF later for styles)

    public JournalEntry(Date date, String content) {
        this.date = date;
        this.content = content;
    }

    public Date getDate() {  // Ensure this getter exists
        return date;
    }

    public String getContent() {  // Ensure this getter exists
        return content;
    }

    @Override
    public String toString() {
        return date.toString();
    }
}