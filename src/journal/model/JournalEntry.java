package journal.model;

import javax.swing.text.StyledDocument;
import java.io.Serializable;
import java.util.Date;

/**
 * Model class for a journal entry (OOP: Encapsulation). Added title and mood emoji.
 * CHANGED: Content is now a StyledDocument to preserve rich text formatting.
 * NEW: Added support for embedded image data.
 */
public class JournalEntry implements Serializable {
    private Date date;
    private StyledDocument styledContent; // Stores StyledDocument
    private String title;   // Custom title
    private String moodEmoji;  // Selected mood emoji (single char)
    private byte[] imageData; // NEW: Embedded image bytes
    private String imageMimeType; // NEW: MIME type for image

    // Constructor takes StyledDocument and image params
    public JournalEntry(Date date, StyledDocument styledContent, String title, String moodEmoji, byte[] imageData, String imageMimeType) {
        this.date = date;
        this.styledContent = styledContent;
        this.title = title != null && !title.trim().isEmpty() ? title.trim() : "Untitled";
        this.moodEmoji = moodEmoji != null && !moodEmoji.isEmpty() ? moodEmoji : "";  // Default empty
        this.imageData = imageData;
        this.imageMimeType = imageMimeType != null ? imageMimeType : "";
    }

    public Date getDate() {
        return date;
    }

    // Getter returns StyledDocument
    public StyledDocument getStyledContent() {
        return styledContent;
    }

    public void setStyledContent(StyledDocument styledContent) {
        this.styledContent = styledContent;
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

    // NEW: Image getters
    public byte[] getImageData() {
        return imageData;
    }

    public void setImageData(byte[] imageData) {
        this.imageData = imageData;
    }

    public String getImageMimeType() {
        return imageMimeType;
    }

    public void setImageMimeType(String imageMimeType) {
        this.imageMimeType = imageMimeType != null ? imageMimeType : "";
    }

    @Override
    public String toString() {
        return (moodEmoji.isEmpty() ? "" : moodEmoji + " ") + title + " - " + date.toString();  // Include emoji
    }
}