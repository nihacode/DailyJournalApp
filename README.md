# VibeNote 📓✨

![VibeNote Banner](https://via.placeholder.com/800x200/8A2BE2/FFFFFF?text=VibeNote+-+Your+Daily+Journal+with+Vibes)  
*(Replace with a custom banner image for extra flair!)*

> **Aesthetic Daily Journal App built with Java Swing**  
> Capture your thoughts, moods, and moments in style. Secure, customizable, and beautifully designed with pastel vibes. 💜💙💛

---

## 🚀 **Quick Overview**
VibeNote is a **desktop journaling app** that turns your daily reflections into a personalized vibe diary. Protected by password, with rich text editing, mood emojis, custom titles, and a searchable list – all wrapped in a pretty, modular GUI using Java Swing/AWT. Perfect for students or anyone practicing OOP while building something fun!

- **Tech Stack**: Java 8+, Swing (GUI), Object Serialization (storage), SHA-256 (security).
- **Version**: 2.0 (with mood emojis and aesthetics).

---

## ✨ **Key Features**
- **Secure Login**: Password-protected (default: "password") with hashed storage.
- **Rich Text Editor**: Bold, italic, underline, color picker, font size changer for expressive entries.
- **Custom Titles & Moods**: Name your entry and pick an emoji mood (😊❤️🔥 etc.) – displayed in the list!
- **Search & Filter**: Real-time search by title in the main view.
- **Edit/Delete**: Select any entry to tweak or trash it.
- **Aesthetic UI**: Pastel purple background, blue buttons, yellow entry highlights, and Nimbus L&F.
- **Splash Screen**: Fades in "VibeNote" in bright purple for that cool startup vibe.
- **Data Persistence**: Entries saved to `journal.dat` (serializable objects).

---

## 📁 **File Structure**
```
DailyJournalApp/  (or VibeNote/)
├── src/
│   └── journal/
│       ├── gui/             # UI Components
│       │   ├── SplashScreen.java
│       │   ├── LoginDialog.java
│       │   ├── MainFrame.java
│       │   ├── EntryEditor.java
│       │   └── JournalApp.java  # Main entry point
│       ├── model/           # Data Models
│       │   └── JournalEntry.java
│       └── util/            # Utilities
│           ├── FileHandler.java
│           └── PasswordUtil.java
└── README.md                # This file!
```

---

## 🛠 **Installation & Setup**
1. **Prerequisites**: 
   - Java JDK 8+ (recommend 11 or 17 for best compatibility).
   - IDE: VS Code with "Extension Pack for Java" (or Eclipse/IntelliJ).

2. **Clone/Download**:
   - Create the folder structure and copy the `.java` files as above.

3. **Compile** (from project root):
   ```
   javac -d target/classes src/journal/**/*.java
   ```

4. **Run**:
   ```
   java -cp target/classes journal.gui.JournalApp
   ```
   - Or in VS Code: Open `JournalApp.java` → Click ▶️ (Run button).

5. **First Launch**:
   - Splash: "VibeNote" fades in purple.
   - Password: Enter "password" (change via code if needed).
   - Files auto-created: `journal.dat` (entries) and `password.hash`.

---

## 🎮 **How to Use**
1. **Login**: Enter password → Enter main dashboard.
2. **New Entry**:
   - Click "New Entry".
   - Title: Type a name (e.g., "Morning Vibes").
   - Mood: Pick an emoji from dropdown (e.g., "😊 Happy").
   - Content: Write, select text → Use toolbar for B/I/U, color, size.
   - Save: Closes and adds to list (with emoji prefix).
3. **View/Search**:
   - List shows "Emoji Title - Date".
   - Search: Type in bar → Filters live.
   - Select entry → "Edit" or "Delete".
4. **Edit**: Reopens editor with pre-filled title/mood/content.
5. **Logout/Close**: App saves automatically.

**Pro Tip**: Use larger font sizes for poetry vibes! 🌟

---

---

## 🔧 **Troubleshooting**
- **Compilation Errors**: Check package/folder match. Run `javac` from root.
- **No GUI**: Ensure Java on desktop (not headless). Nimbus may fail – code falls back gracefully.
- **Password Reset**: Delete `password.hash` → Defaults to "password".
- **Emojis Missing**: Unicode issue? Use Java 11+ or system font with emoji support.
- **VS Code Issues**: Clean workspace (Ctrl+Shift+P → "Java: Clean Workspace") and reload.

**Common Fix**: `java -version` → Update if <8.

---

---

---

**Built with ❤️ by Niharika Singh and Netal Gupta | October 2025**  
*Inspired by daily vibes and Java magic. Share your journals – stay inspired! 🌈*  

---