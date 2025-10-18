package journal.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Model class for a journal entry (OOP: Encapsulation). Added title and mood emoji.
 */
public class JournalEntry implements Serializable {
    private Date date;
    private String content; // Plain text
    private String title;   // Custom title
    private String moodEmoji;  // NEW: Selected mood emoji (single char)

    public JournalEntry(Date date, String content, String title, String moodEmoji) {
        this.date = date;
        this.content = content;
        this.title = title != null && !title.trim().isEmpty() ? title.trim() : "Untitled";
        this.moodEmoji = moodEmoji != null && !moodEmoji.isEmpty() ? moodEmoji : "";  // Default empty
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