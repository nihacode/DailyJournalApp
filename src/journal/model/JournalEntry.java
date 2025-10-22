package journal.model;

import javax.swing.text.StyledDocument;
import javax.swing.text.DefaultStyledDocument; // ADDED: For content
import java.io.Serializable;
import java.util.Date;

/**
 * Model class for a journal entry (OOP: Encapsulation). Added title and mood emoji.
 * CHANGED: Content is now a StyledDocument to preserve rich text formatting.
 */
public class JournalEntry implements Serializable {
    private Date date;
    private StyledDocument styledContent; // CHANGED: Now stores StyledDocument
    private String title;   // Custom title
    private String moodEmoji;  // NEW: Selected mood emoji (single char)

    // CHANGED: Constructor takes StyledDocument
    public JournalEntry(Date date, StyledDocument styledContent, String title, String moodEmoji) {
        this.date = date;
        this.styledContent = styledContent;
        this.title = title != null && !title.trim().isEmpty() ? title.trim() : "Untitled";
        this.moodEmoji = moodEmoji != null && !moodEmoji.isEmpty() ? moodEmoji : "";  // Default empty
    }

    public Date getDate() {
        return date;
    }

    // CHANGED: Getter returns StyledDocument
    public StyledDocument getStyledContent() {
        return styledContent;
    }

    // REMOVED: getContent() which returned a plain String.

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title != null && !title.trim().isEmpty() ? title.trim() : "Untitled";
    }

    public String getMoodEmoji() {
        return moodEmoji;
    }

    public void setMoodEmoji(String moodEmoji) {
        this.moodEmoji = moodEmoji != null && !moodEmoji.isEmpty() ? moodEmoji : "";
    }

    @Override
    public String toString() {
        return (moodEmoji.isEmpty() ? "" : moodEmoji + " ") + title + " - " + date.toString();  // NEW: Include emoji
    }
}